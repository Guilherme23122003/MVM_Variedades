package dev2.plastic.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemConfirmacaoResponseDTO {

    private String nomeProduto;
    private Integer quantidade;
    private BigDecimal precoUnitario;
}
