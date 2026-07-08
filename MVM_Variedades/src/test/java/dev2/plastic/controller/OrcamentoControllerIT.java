package dev2.plastic.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class OrcamentoControllerIT {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private FornecedorRepository fornecedorRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Test
    void deveCriarOrcamentoViaAPI() throws Exception {
        // =========================
        // Arrange - Dados no H2
        // =========================
        Fornecedor fornecedor = new Fornecedor();
        fornecedor.setId(1L);
        fornecedorRepository.save(fornecedor);

        Produto produto = new Produto();
        produto.setId(1L);
        produto.setNome("Plástico ABS");
        produto.setPrecoBase(new BigDecimal("50.00"));
        produtoRepository.save(produto);

        ItemRequestDTO item = ItemRequestDTO.builder()
                .produtoId(1L)
                .quantidade(3)
                .build();

        OrcamentoRequestDTO request = OrcamentoRequestDTO.builder()
                .fornecedorId(1L)
                .itens(List.of(item))
                .build();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        String body = objectMapper.writeValueAsString(request);
        HttpEntity<String> entity = new HttpEntity<>(body, headers);

        String url = "http://localhost:" + port + "/orcamentos";

        // =========================
        // Act
        // =========================
        ResponseEntity<String> response =
                restTemplate.postForEntity(url, entity, String.class);

        // =========================
        // Assert
        // =========================
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
    }
}