package dev2.plastic.service;

import dev2.plastic.dto.request.ItemRequestDTO;
import dev2.plastic.dto.request.OrcamentoRequestDTO;
import dev2.plastic.dto.response.ItemResponseDTO;
import dev2.plastic.dto.response.OrcamentoResponseDTO;
import dev2.plastic.model.*;
import dev2.plastic.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrcamentoServiceImpl implements OrcamentoService {

    private final OrcamentoRepository orcamentoRepository;
    private final FornecedorRepository fornecedorRepository;
    private final ProdutoRepository produtoRepository;

    public OrcamentoServiceImpl(OrcamentoRepository orcamentoRepository,
                                FornecedorRepository fornecedorRepository,
                                ProdutoRepository produtoRepository) {
        this.orcamentoRepository = orcamentoRepository;
        this.fornecedorRepository = fornecedorRepository;
        this.produtoRepository = produtoRepository;
    }

    @Override
    public OrcamentoResponseDTO criarOrcamento(OrcamentoRequestDTO dto) {

        Fornecedor fornecedor = fornecedorRepository.findById(dto.getFornecedorId())
                .orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));

        Orcamento orcamento = new Orcamento();
        orcamento.setDataCriacao(LocalDateTime.now());
        orcamento.setStatus("PENDENTE");
        orcamento.setFornecedor(fornecedor);

        List<ItemOrcamento> itens = new ArrayList<>();
        double valorTotal = 0.0;

        for (ItemRequestDTO itemDTO : dto.getItens()) {

            Produto produto = produtoRepository.findById(itemDTO.getProdutoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            ItemOrcamento item = new ItemOrcamento();
            item.setProduto(produto);
            item.setQuantidade(itemDTO.getQuantidade());
            item.setPrecoUnitario(produto.getPrecoBase());
            item.setOrcamento(orcamento);

            valorTotal += produto.getPrecoBase() * itemDTO.getQuantidade();
            itens.add(item);
        }

        orcamento.setItens(itens);

        Orcamento salvo = orcamentoRepository.save(orcamento);

        // Montando resposta
        OrcamentoResponseDTO response = new OrcamentoResponseDTO();
        response.setId(salvo.getId());
        response.setDataCriacao(salvo.getDataCriacao());
        response.setStatus(salvo.getStatus());
        response.setValorTotal(valorTotal);

        List<ItemResponseDTO> itensResponse = new ArrayList<>();

        for (ItemOrcamento item : salvo.getItens()) {
            ItemResponseDTO itemResp = new ItemResponseDTO();
            itemResp.setNomeProduto(item.getProduto().getNome());
            itemResp.setQuantidade(item.getQuantidade());
            itemResp.setPrecoUnitario(item.getPrecoUnitario());
            itemResp.setSubtotal(item.getPrecoUnitario() * item.getQuantidade());
            itensResponse.add(itemResp);
        }

        response.setItens(itensResponse);

        return response;
    }
}