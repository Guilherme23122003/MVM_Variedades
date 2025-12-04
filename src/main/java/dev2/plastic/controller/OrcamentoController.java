package dev2.plastic.controller;

import dev2.plastic.model.OrcamentoModel;
import dev2.plastic.service.OrcamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orcamento")
public class OrcamentoController {

    @Autowired
    private OrcamentoService orcamentoService;

    @PostMapping
    public ResponseEntity<String> solicitarOrcamento(@RequestBody OrcamentoModel orcamentoModel){

        OrcamentoModel salvo = orcamentoService.salvar(orcamentoModel);

        String link = orcamentoService.gerarLinkWhatzap(salvo);

        return ResponseEntity.status(HttpStatus.CREATED).body(link);
    }

    @GetMapping("/abrir")
    public ResponseEntity<Void> abrirWhatsApp(
            @RequestParam String nomeDoCliente,
            @RequestParam String descricao
    ) {
        OrcamentoModel template = new OrcamentoModel();
        template.setNomeDoCliente(nomeDoCliente);
        template.setDescricao(descricao);

        String link = orcamentoService.gerarLinkWhatzap(template);

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .header("Location", link)
                .build();

    }

    @GetMapping("/todos")
    public List<OrcamentoModel> listarTodos() {
        return orcamentoService.listarTodos();
    }
}