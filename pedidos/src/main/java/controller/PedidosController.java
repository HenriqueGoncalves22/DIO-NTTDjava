package controller;

import entity.Pedido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import service.PedidoService;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidosController {
    private PedidoService service;

    public void PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Pedido> simularPedido(@RequestBody List<Long> produtosIds) {
        Pedido response = service.simularPedido(produtosIds);
        return ResponseEntity.ok(response);
    }
}

