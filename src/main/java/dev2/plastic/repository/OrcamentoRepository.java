package dev2.plastic.repository;

import dev2.plastic.model.Orcamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrcamentoRepository extends JpaRepository<Orcamento, Long> {
    List<Orcamento> findByStatus(String status);

    List<Orcamento> findByFornecedorId(Long fornecedorId);
}