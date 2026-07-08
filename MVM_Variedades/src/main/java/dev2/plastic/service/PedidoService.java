package dev2.plastic.service;

import dev2.plastic.dto.request.PedidoConfirmacaoRequestDTO;
import dev2.plastic.dto.request.PedidoOrcamentoRequestDTO;
import dev2.plastic.dto.response.PedidoOrcamentoResponseDTO;
import java.util.List;

List<Pedido> listarPedidos();

public interface PedidoService {

    PedidoOrcamentoResponseDTO gerarResumoOrcamento(PedidoOrcamentoRequestDTO request);

    Long confirmarPedido(PedidoConfirmacaoRequestDTO request);
}