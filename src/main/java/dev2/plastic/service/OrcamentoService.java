package dev2.plastic.service;

import dev2.plastic.model.OrcamentoModel;
import dev2.plastic.repository.OrcamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class OrcamentoService {
    @Value("${app.whatsapp.number}")
    private String meuWhatzap;

    @Autowired
    private OrcamentoRepository repository;

    public OrcamentoModel salvar(OrcamentoModel model){
        return repository.save(model);
    }

    public String gerarLinkWhatzap(OrcamentoModel orcamentoModel) {
        try {
            String mensagem = String.format(
                    "Olá! Meu nome é %s e gostaria de solicitar um orçamento.%nDescrição do produto: %s",
                    orcamentoModel.getNomeDoCliente(),
                    orcamentoModel.getDescricao()
            );

            String encondeMessage = URLEncoder.encode(mensagem, StandardCharsets.UTF_8.toString());
            return "http://api.whatsapp.com/send?phone=" + meuWhatzap + "&text=" + encondeMessage;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Erro ao codificar a mensagem do Whatzzap ", e);
        }
    }

    public List<OrcamentoModel> listarTodos() {
        return repository.findAll();
    }
}