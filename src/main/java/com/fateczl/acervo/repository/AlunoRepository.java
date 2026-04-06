package com.fateczl.acervo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fateczl.acervo.model.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, String> 
{
    Aluno findByCpf( String cpf);
    Aluno findByEmail(String email);
}
