package com.fateczl.acervo.controller;

import com.fateczl.acervo.model.Aluno;
import com.fateczl.acervo.service.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AlunoController {

    @Autowired
    private AlunoService alunoService;

    @GetMapping("/cadastroAluno")
    public String mostrarFormularioCadastroAluno() {
        return "cadastroAluno";  // Página HTML para o formulário de cadastro do aluno
    }

    @PostMapping("/cadastroAluno")
    public String cadastrarAluno(Aluno aluno) {
        try {
            alunoService.cadastrarAluno(aluno);
            return "redirect:/";  // Redireciona para a página inicial após cadastro
        } catch (IllegalArgumentException e) {
            // Se o CPF já estiver cadastrado, exibe uma mensagem de erro
            return "erroCadastro";  // Página de erro
        }
    }
}
