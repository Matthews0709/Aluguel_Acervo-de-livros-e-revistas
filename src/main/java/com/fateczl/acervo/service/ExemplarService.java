package com.fateczl.acervo.service;

import java.util.List;

import com.fateczl.acervo.model.Exemplar;
import com.fateczl.acervo.model.Livro;
import com.fateczl.acervo.model.Revista;
import com.fateczl.acervo.repository.ExemplarRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExemplarService {

    @Autowired
    private ExemplarRepository exemplarRepository;
    
    public Exemplar cadastrarExemplar(Exemplar exemplar) {
        if (exemplar instanceof Livro) {
            Livro livro = (Livro) exemplar;
            if (!validarISBN(livro.getISBN())) {
                throw new IllegalArgumentException("ISBN inválido. O ISBN deve ter 13 dígitos.");
            }
        } else if (exemplar instanceof Revista) {
            Revista revista = (Revista) exemplar;
            if (!validarISSN(revista.getIssn())) {
                throw new IllegalArgumentException("ISSN inválido. O ISSN deve ter 8 dígitos.");
            }
        }
        
        return exemplarRepository.save(exemplar);
    }

    public Exemplar obterExemplarPorCodigo(Integer codigo) {
        return exemplarRepository.findById(codigo).orElse(null);  // Recupera o exemplar pelo código
    }

    public List<Exemplar> listarExemplaresDisponiveis() {
        return exemplarRepository.findByDisponivelTrue();  // Método customizado para exemplares disponíveis
    }

     public void atualizarExemplar(Exemplar exemplar) {
        exemplarRepository.save(exemplar);  // Atualiza o exemplar no banco de dados
    }

    public Exemplar obterExemplarPorCodigo(int codigo) {
        return exemplarRepository.findById(codigo).orElse(null);
    }

     public boolean validarISBN(String isbn) {
        return isbn != null && isbn.length() == 13 && isbn.matches("[0-9]+");
    }

    public boolean validarISSN(String issn) {
        return issn != null && issn.length() == 8 && issn.matches("[0-9]+");
    }

}
