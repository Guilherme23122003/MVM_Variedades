package dev2.plastic.controller;

import dev2.plastic.dto.request.PedidoOrcamentoRequestDTO;
import dev2.plastic.dto.response.PedidoOrcamentoResponseDTO;
import dev2.plastic.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/cliente/pedidos")
@RequiredArgsConstructor
public class PedidoClienteController {

    private final PedidoService pedidoService;

    @PostMapping("/orcamento")
    public PedidoOrcamentoResponseDTO solicitarOrcamento(
            @RequestBody PedidoOrcamentoRequestDTO request) {

        return pedidoService.gerarResumoOrcamento(request);
    }
}