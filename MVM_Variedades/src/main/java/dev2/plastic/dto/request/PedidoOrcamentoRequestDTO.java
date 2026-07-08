package dev2.plastic.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PedidoOrcamentoRequestDTO {

    @NotNull(message = "Cliente é obrigatório")
    @Valid
    private ClienteRequestDTO cliente;

    @NotEmpty(message = "Informe ao menos um item")
    @Valid
    private List<ItemPedidoRequestDTO> itens;
}