package com.fateczl.acervo.controller;

import com.fateczl.acervo.model.Aluno;
import com.fateczl.acervo.model.Exemplar;
import com.fateczl.acervo.model.Locacao;
import com.fateczl.acervo.service.LocacaoService;
import com.fateczl.acervo.service.AlunoService;
import com.fateczl.acervo.service.ExemplarService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class LocacaoController {

    @Autowired
    private LocacaoService locacaoService;

    @Autowired
    private AlunoService alunoService;

    @Autowired
    private ExemplarService exemplarService;

    @GetMapping("/retiradaExemplar")
    public String mostrarFormularioRetirada(Model model) {
        // Busca todos os exemplares disponíveis para locação
        List<Exemplar> exemplaresDisponiveis = exemplarService.listarExemplaresDisponiveis();
        model.addAttribute("exemplares", exemplaresDisponiveis); // Passa os exemplares disponíveis para a view
        return "retiradaExemplar"; // Página para o formulário de retirada
    }

    @PostMapping("/confirmarRetirada")
    public String confirmarRetirada(@RequestParam String cpf,  // Alterado para CPF
                                 @RequestParam Integer exemplarCodigo, 
                                 @RequestParam int quantidadeDias) {

        // Busca o aluno pelo CPF
         Aluno aluno = alunoService.obterAlunoPorCpf(cpf);  // Aluno agora é buscado pelo CPF
        if (aluno == null) {
            return "erroLocacao";  // Se o aluno não for encontrado, retorna erro
        }

        // Busca o exemplar pelo código
        Exemplar exemplar = exemplarService.obterExemplarPorCodigo(exemplarCodigo);  
        if (exemplar == null || exemplar.getQuantidade() <= 0) {
            return "erroLocacao";  // Se o exemplar não for encontrado ou não estiver disponível, retorna erro
        }

    // Cria a locação
        Locacao locacao = new Locacao();
        locacao.setAluno(aluno);
        locacao.setExemplar(exemplar);
        locacao.setQuantidadeDias(quantidadeDias);
        locacao.setDataRetirada(new java.util.Date());  // Data de retirada é a data atual

    // Marca o exemplar como não disponível (reduz a quantidade)
        exemplar.setQuantidade(exemplar.getQuantidade() - 1);
        exemplarService.atualizarExemplar(exemplar);  // Atualiza o exemplar no banco de dados

    // Cadastra a locação no banco de dados
        locacaoService.cadastrarLocacao(locacao);  

        return "redirect:/";  // Redireciona para a página inicial ou a página de sucesso
    }
    
}