package com.fateczl.acervo.service;

import com.fateczl.acervo.model.Locacao;
import com.fateczl.acervo.repository.LocacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LocacaoService {

    @Autowired
    private LocacaoRepository locacaoRepository;

    /**
     * Método para cadastrar uma nova locação.
     * 
     * @param locacao A locação a ser registrada.
     * @return A locação salva.
     */
    public Locacao cadastrarLocacao(Locacao locacao) {
        // Você pode adicionar alguma lógica extra aqui, como por exemplo, 
        // validar a quantidade de dias, ou fazer algum cálculo relacionado.
        
        // Salva a locação no banco de dados
        return locacaoRepository.save(locacao);
    }
}