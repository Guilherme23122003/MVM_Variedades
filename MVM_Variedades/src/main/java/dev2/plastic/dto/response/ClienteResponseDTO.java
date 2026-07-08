package dev2.plastic.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteResponseDTO {

    private String nomeCompleto;
    private String cpfCnpj;
    private String telefone;
    private String endereco;
}