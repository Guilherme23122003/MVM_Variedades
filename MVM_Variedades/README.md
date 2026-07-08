```mermaid

classDiagram
    direction LR

    class PlasticApplication {
        +main(String[] args)
    }

    class OrcamentoController {
        +solicitarOrcamento(OrcamentoModel) : String
        +abrirWhatsApp(String nomeDoCliente, String descricao) : ResponseEntity~Void~
    }

    class OrcamentoService {
        -String meuWhatzap
        +gerarLinkWhatzap(OrcamentoModel) : String
    }

    class OrcamentoRepository {
        <<interface>>
        +save(OrcamentoModel)
        +findById(Long)
        +findAll()
        +deleteById(Long)
    }

    class OrcamentoModel {
        +Long id
        +String nomeDoCliente
        +String email
        +String descricao
        +double valorEstimado
    }

    %% RELACIONAMENTOS
    PlasticApplication --> OrcamentoController : inicia aplicação
    OrcamentoController --> OrcamentoService : usa
    OrcamentoService --> OrcamentoRepository : pode usar futuramente
    OrcamentoController --> OrcamentoModel : recebe via RequestBody e RequestParam
    OrcamentoService --> OrcamentoModel : gera link WhatsApp usando dados
    OrcamentoRepository --> OrcamentoModel : entidade JPA mapeada