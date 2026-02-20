package dev2.plastic.dto.request;

import java.util.List;

public class OrcamentoRequestDTO {

    private Long fornecedorId;
    private List<ItemRequestDTO> itens;

    public Long getFornecedorId() {
        return fornecedorId;
    }

    public void setFornecedorId(Long fornecedorId) {
        this.fornecedorId = fornecedorId;
    }

    public List<ItemRequestDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemRequestDTO> itens) {
        this.itens = itens;
    }
}

