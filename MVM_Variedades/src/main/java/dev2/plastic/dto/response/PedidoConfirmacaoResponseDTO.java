package dev2.plastic.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoConfirmacaoResponseDTO {

    private String numeroPedido;
    private LocalDateTime dataConfirmacao;
    private ClienteResponseDTO cliente;
    private List<ItemConfirmacaoResponseDTO> itens;
    private BigDecimal valorTotal;
}
