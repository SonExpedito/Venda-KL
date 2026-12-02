package com.goti.venda.config;
import org.springframework.context.annotation.Configuration;
import org.springframework.aot.hint.annotation.RegisterReflectionForBinding;
@Configuration(proxyBeanMethods=false)
@RegisterReflectionForBinding({com.goti.venda.dto.VendaDTOs.RequisicaoCompraDTO.class, com.goti.venda.dto.VendaDTOs.MensagemSolicitacaoDTO.class, com.goti.venda.dto.VendaDTOs.MensagemRespostaDTO.class, com.goti.venda.model.Pedido.class, com.goti.venda.model.Pedido.StatusPedido.class})
public class NativeHintsConfig {}
