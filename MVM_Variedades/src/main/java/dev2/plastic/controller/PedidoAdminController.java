package dev2.plastic.controller;

import dev2.plastic.dto.request.PedidoConfirmacaoRequestDTO;
import dev2.plastic.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/admin/pedidos")
@RequiredArgsConstructor
public class PedidoAdminController {

    private final PedidoService pedidoService;

    @PostMapping("/confirmar")
    public Long confirmarPedido(@RequestBody PedidoConfirmacaoRequestDTO request) {
        return pedidoService.confirmarPedido(request);
    }
    @GetMapping
public List<Pedido> listarPedidos() {
    return pedidoService.listarPedidos();
}
}
