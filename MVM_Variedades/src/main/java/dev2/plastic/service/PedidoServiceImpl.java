package dev2.plastic.service;

import dev2.plastic.dto.request.PedidoConfirmacaoRequestDTO;
import dev2.plastic.dto.request.PedidoOrcamentoRequestDTO;
import dev2.plastic.dto.response.PedidoOrcamentoResponseDTO;
import dev2.plastic.enums.StatusPedido;
import dev2.plastic.model.Pedido;
import dev2.plastic.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;

    // ETAPA 1 - Cliente solicita orçamento (não salva no banco)
    @Override
    public PedidoOrcamentoResponseDTO gerarResumoOrcamento(PedidoOrcamentoRequestDTO request) {

        return PedidoOrcamentoResponseDTO.builder()
                .mensagem("Orçamento gerado com sucesso para " + request.getCliente().getNomeCompleto())
                .linkWhatsapp("https://wa.me/seu_numero")
                .build();
    }

    // ETAPA 2 - Admin confirma pedido (salva no MySQL)
    @Override
    public Long confirmarPedido(PedidoConfirmacaoRequestDTO request) {

        Pedido pedido = Pedido.builder()
                .numeroPedido("PED-" + System.currentTimeMillis())
                .nomeCliente(request.getCliente().getNomeCompleto())
                .telefoneCliente(request.getCliente().getTelefone())
                .status(StatusPedido.CONFIRMADO)
                .dataCriacao(LocalDateTime.now())
                .dataConfirmacao(LocalDateTime.now())
                .valorTotal(request.getValorTotal()) // valor manual
                .build();

        Pedido salvo = pedidoRepository.save(pedido);
        return salvo.getId();
    }
    @Override
public List<Pedido> listarPedidos() {
    return pedidoRepository.findAll();
}
}