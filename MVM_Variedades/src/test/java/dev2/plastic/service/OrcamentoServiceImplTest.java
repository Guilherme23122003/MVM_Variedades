package dev2.plastic.service;

import dev2.plastic.dto.request.*;
import dev2.plastic.model.Pedido;
import dev2.plastic.repository.PedidoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PedidoServiceImplTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @InjectMocks
    private PedidoServiceImpl service;

    private PedidoOrcamentoRequestDTO orcamentoRequest;
    private PedidoConfirmacaoRequestDTO confirmacaoRequest;

    @BeforeEach
    void setup() {

        // Request de orçamento
        ItemPedidoRequestDTO itemOrcamento = new ItemPedidoRequestDTO();
        itemOrcamento.setNomeProduto("Plástico ABS");
        itemOrcamento.setQuantidade(2);

        ClienteDTO cliente = new ClienteDTO();
        cliente.setNomeCompleto("Guilherme");
        cliente.setCpfCnpj("123");
        cliente.setTelefone("11999999999");
        cliente.setEndereco("Rua Teste");

        orcamentoRequest = new PedidoOrcamentoRequestDTO();
        orcamentoRequest.setCliente(cliente);
        orcamentoRequest.setItens(List.of(itemOrcamento));

        // Request de confirmação (valor manual definido pelo admin)
        ItemConfirmacaoRequestDTO itemConfirmacao = new ItemConfirmacaoRequestDTO();
        itemConfirmacao.setNomeProduto("Plástico ABS");
        itemConfirmacao.setQuantidade(2);
        itemConfirmacao.setPrecoUnitario(new BigDecimal("50.00"));

        confirmacaoRequest = new PedidoConfirmacaoRequestDTO();
        confirmacaoRequest.setCliente(cliente);
        confirmacaoRequest.setItens(List.of(itemConfirmacao));
        confirmacaoRequest.setValorTotal(new BigDecimal("100.00")); // VALOR MANUAL
    }

    @Test
    void deveGerarResumoOrcamentoSemPreco() {

        var response = service.gerarResumoOrcamento(orcamentoRequest);

        assertNotNull(response);
        assertTrue(response.getMensagem().contains("Orçamento gerado"));
    }

    @Test
    void deveConfirmarPedidoComValorManual() {

        // Captura o pedido salvo
        ArgumentCaptor<Pedido> captor = ArgumentCaptor.forClass(Pedido.class);

        when(pedidoRepository.save(any(Pedido.class)))
                .thenAnswer(invocation -> {
                    Pedido p = invocation.getArgument(0);
                    p.setId(1L);
                    return p;
                });

        Long id = service.confirmarPedido(confirmacaoRequest);

        verify(pedidoRepository, times(1)).save(captor.capture());

        Pedido pedidoSalvo = captor.getValue();

        assertNotNull(id);
        assertEquals(1L, id);
        assertEquals(new BigDecimal("100.00"), pedidoSalvo.getValorTotal());
        assertEquals("Guilherme", pedidoSalvo.getNomeCliente());
    }

    @Test
    void deveSalvarComValorZeroQuandoNaoInformado() {

        confirmacaoRequest.setValorTotal(BigDecimal.ZERO);

        when(pedidoRepository.save(any(Pedido.class)))
                .thenAnswer(invocation -> {
                    Pedido p = invocation.getArgument(0);
                    p.setId(2L);
                    return p;
                });

        Long id = service.confirmarPedido(confirmacaoRequest);

        assertEquals(2L, id);
        verify(pedidoRepository, times(1)).save(any(Pedido.class));
    }
}