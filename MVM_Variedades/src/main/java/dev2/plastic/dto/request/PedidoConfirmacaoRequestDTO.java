package dev2.plastic.dto.request;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PedidoConfirmacaoRequestDTO {

    private ClienteRequestDTO cliente;
    private List<ItemConfirmacaoRequestDTO> itens;

    // valor definido manualmente pelo admin
    private BigDecimal valorTotal;
}