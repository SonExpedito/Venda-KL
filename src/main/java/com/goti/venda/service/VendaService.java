package com.goti.venda.service;
import com.goti.venda.config.*;
import com.goti.venda.dto.VendaDTOs.*;
import com.goti.venda.model.Pedido;
import com.goti.venda.model.Pedido.StatusPedido;
import com.goti.venda.repository.PedidoRepository;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class VendaService {
    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(VendaService.class);
    private final PedidoRepository pedidos;
    private final MensageriaJson mensageria;
    public VendaService(PedidoRepository pedidos, MensageriaJson mensageria) { this.pedidos=pedidos; this.mensageria=mensageria; }
    public record Resultado(String protocolo, boolean enviado) {}
    public Resultado iniciarCompra(String usuarioId, String liveId, int quantidade) {
        String protocolo=UUID.randomUUID().toString();
        pedidos.saveAndFlush(new Pedido(protocolo,liveId,usuarioId,quantidade));
        return new Resultado(protocolo,publicar(protocolo,liveId,quantidade));
    }
    private boolean publicar(String protocolo,String liveId,int quantidade) {
        try { mensageria.enviar(RabbitMQConfig.ROUTING_KEY_SOLICITACAO,new MensagemSolicitacaoDTO(protocolo,liveId,quantidade)); return true; }
        catch (IllegalStateException e) { LOG.warn("Publicação do pedido {} não confirmada; reenvio disponível.", protocolo); return false; }
    }
    public Resultado reenviar(Pedido p) { return new Resultado(p.getProtocolo(),publicar(p.getProtocolo(),p.getLiveId(),p.getQuantidade())); }
    @RabbitListener(queues=RabbitMQConfig.FILA_RESPOSTA)
    @Transactional
    public void receberRespostaProduto(Message mensagem) {
        var resposta=mensageria.ler(mensagem,MensagemRespostaDTO.class);
        pedidos.findById(resposta.protocolo()).ifPresent(p -> {
            if(p.getStatus()!=StatusPedido.PROCESSANDO) return;
            p.setStatus(resposta.aprovado()?StatusPedido.COMPRA_REALIZADA:StatusPedido.COMPRA_RECUSADA);
            p.setMensagem(resposta.motivo());
        });
    }
    public Optional<Pedido> buscarPorProtocolo(String protocolo,String usuarioId) {return pedidos.findById(protocolo).filter(p->usuarioId.equals(p.getUsuarioId()));}
    public List<Pedido> listar(String usuarioId) { return pedidos.findByUsuarioIdOrderByDataCriacaoDesc(usuarioId); }
}
