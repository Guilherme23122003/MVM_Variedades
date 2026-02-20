package dev2.plastic.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public class OrcamentoResponseDTO {

    private Long id;
    private LocalDateTime dataCriacao;
    private String status;
    private Double valorTotal;
    private List<ItemResponseDTO> itens;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public List<ItemResponseDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemResponseDTO> itens) {
        this.itens = itens;
    }
}
