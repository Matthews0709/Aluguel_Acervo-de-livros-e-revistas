package com.fateczl.acervo.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("livro")
@Getter
@Setter
public class Livro extends Exemplar
{
    private String ISBN;
    private String edicao;
}
