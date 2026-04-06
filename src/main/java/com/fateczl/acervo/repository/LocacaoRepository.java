package com.fateczl.acervo.repository;

import com.fateczl.acervo.model.Locacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocacaoRepository extends JpaRepository<Locacao, Long> {
    
}
