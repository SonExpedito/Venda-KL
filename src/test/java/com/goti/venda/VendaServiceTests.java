package com.goti.venda;

import com.goti.venda.config.MensageriaJson;
import com.goti.venda.repository.PedidoRepository;
import com.goti.venda.service.VendaService;
import com.goti.venda.model.Pedido;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VendaServiceTests {
    @Test void consultaNaoExpoePedidoDeOutroUsuario() {
        var repo = mock(PedidoRepository.class);
        var venda = new VendaService(repo, mock(MensageriaJson.class));
        when(repo.findById("p1")).thenReturn(Optional.of(new Pedido("p1", "l1", "u1", 1)));
        assertTrue(venda.buscarPorProtocolo("p1", "u1").isPresent());
        assertTrue(venda.buscarPorProtocolo("p1", "u2").isEmpty());
    }
}
