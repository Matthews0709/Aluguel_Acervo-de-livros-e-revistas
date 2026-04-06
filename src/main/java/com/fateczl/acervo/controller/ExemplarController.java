package com.fateczl.acervo.controller;

import com.fateczl.acervo.model.Exemplar;
import com.fateczl.acervo.service.ExemplarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ExemplarController {

    @Autowired
    private ExemplarService exemplarService;

    @GetMapping("/cadastroExemplar")
    public String mostrarFormularioCadastroExemplar() {
        return "cadastroExemplar";  // Página HTML para o formulário de cadastro de exemplar
    }

    @PostMapping("/cadastroExemplar")
    public String cadastrarExemplar(Exemplar exemplar) {
        exemplarService.cadastrarExemplar(exemplar);
        return "redirect:/";  // Redireciona para a página inicial após cadastro
    }
}