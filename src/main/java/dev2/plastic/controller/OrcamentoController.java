package dev2.plastic.controller;

import dev2.plastic.dto.request.OrcamentoRequestDTO;
import dev2.plastic.dto.response.OrcamentoResponseDTO;
import dev2.plastic.service.OrcamentoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orcamentos")
public class OrcamentoController {

    private final OrcamentoService orcamentoService;

    public OrcamentoController(OrcamentoService orcamentoService) {
        this.orcamentoService = orcamentoService;
    }

    @PostMapping
    public OrcamentoResponseDTO criar(@RequestBody OrcamentoRequestDTO dto) {
        return orcamentoService.criarOrcamento(dto);
    }
}