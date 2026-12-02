package com.goti.venda.controller;
import com.goti.venda.dto.VendaDTOs.RequisicaoCompraDTO;
import com.goti.venda.model.Pedido;
import com.goti.venda.security.JwtUtil;
import com.goti.venda.service.VendaService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/vendas")
public class VendaController {
    private final VendaService vendas;
    private final JwtUtil jwt;
    public VendaController(VendaService vendas,JwtUtil jwt){this.vendas=vendas;this.jwt=jwt;}
    private ResponseEntity<?> resposta(VendaService.Resultado r) {
        return ResponseEntity.status(202).body(Map.of("status","PROCESSANDO","protocolo",r.protocolo(),"mensagem",r.enviado()?"Pedido enviado. Aguardando confirmação.":"Pedido salvo, mas o envio não foi confirmado. Consulte o painel e reenvie o mesmo pedido se necessário."));
    }
    @PostMapping("/comprar")
    public ResponseEntity<?> comprar(@RequestBody RequisicaoCompraDTO dto,@CookieValue(name="jwt_token",required=false) String token) {
        String usuario=jwt.validar(token).getSubject();
        if(dto.liveId()==null || dto.liveId().isBlank() || dto.liveId().length()>100 || dto.quantidade()==null || dto.quantidade()<1 || dto.quantidade()>100) return ResponseEntity.badRequest().body(Map.of("erro","Informe uma live e de 1 a 100 ingressos."));
        return resposta(vendas.iniciarCompra(usuario,dto.liveId(),dto.quantidade()));
    }
    @GetMapping("/pedidos") public ResponseEntity<List<Pedido>> listar(@CookieValue(name="jwt_token",required=false) String token){return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(vendas.listar(jwt.validar(token).getSubject()));}
    @GetMapping("/pedidos/{protocolo}") public ResponseEntity<Pedido> consultar(@PathVariable String protocolo,@CookieValue(name="jwt_token",required=false) String token){return vendas.buscarPorProtocolo(protocolo,jwt.validar(token).getSubject()).map(p->ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(p)).orElse(ResponseEntity.notFound().build());}
    @PostMapping("/pedidos/{protocolo}/reenviar") public ResponseEntity<?> reenviar(@PathVariable String protocolo,@CookieValue(name="jwt_token",required=false) String token){
        var pedido=vendas.buscarPorProtocolo(protocolo,jwt.validar(token).getSubject());
        if(pedido.isEmpty()) return ResponseEntity.notFound().build();
        if(pedido.get().getStatus()!=Pedido.StatusPedido.PROCESSANDO) return ResponseEntity.status(409).body(Map.of("erro","Pedido já finalizado."));
        return resposta(vendas.reenviar(pedido.get()));
    }
}
