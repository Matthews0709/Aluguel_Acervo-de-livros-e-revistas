package com.fateczl.acervo.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("revista")
@Getter
@Setter
public class Revista extends Exemplar
{
    private String issn;
}
