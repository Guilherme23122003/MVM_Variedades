package dev2.plastic.service;

import dev2.plastic.dto.request.OrcamentoRequestDTO;
import dev2.plastic.dto.response.OrcamentoResponseDTO;

public interface OrcamentoService {

    OrcamentoResponseDTO criarOrcamento(OrcamentoRequestDTO dto);
}