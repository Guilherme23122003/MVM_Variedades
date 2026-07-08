package dev2.plastic.dto.request;

import lombok.Data;

@Data
public class ItemPedidoRequestDTO {
    private String nomeProduto;
    private Integer quantidade;
    private Double precoUnitario;
}