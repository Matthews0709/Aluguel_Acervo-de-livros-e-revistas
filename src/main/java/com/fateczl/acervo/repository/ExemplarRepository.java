package com.fateczl.acervo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fateczl.acervo.model.Exemplar;

public interface  ExemplarRepository extends JpaRepository<Exemplar, Integer> {
    
      List<Exemplar> findByDisponivelTrue();
}
