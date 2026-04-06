
package com.fateczl.acervo.controller;

import com.fateczl.acervo.service.AlunoService;
import com.fateczl.acervo.model.Aluno;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {

    @Autowired
    private AlunoService alunoService;

    @PostMapping("/login")
    public String login(String email, String senha, Model model) {
        Aluno aluno = alunoService.validarLogin(email, senha);
        if (aluno != null) {
            return "redirect:/home";  // Página inicial após login bem-sucedido
        } else {
            model.addAttribute("erro", "Credenciais inválidas");
            return "login";  // Volta para a tela de login com erro
        }
    }
}