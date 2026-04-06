package com.fateczl.acervo.model;


import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Locacao 
{

    @Id
    private Long id;

    @ManyToOne
    private Aluno aluno;

    @ManyToOne
    private Exemplar exemplar;  // Pode ser tanto um Livro quanto uma Revista

    private Date dataRetirada;
    private int quantidadeDias;

}
