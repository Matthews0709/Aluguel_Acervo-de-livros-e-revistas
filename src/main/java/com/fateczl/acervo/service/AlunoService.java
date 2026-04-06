package com.fateczl.acervo.service;

import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.fateczl.acervo.model.Aluno;
import com.fateczl.acervo.repository.AlunoRepository;
import com.fateczl.acervo.util.CPFValidator;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

     @Autowired
    private BCryptPasswordEncoder passwordEncoder;

 public Aluno cadastrarAluno(Aluno aluno) {
        // Verifica se o CPF é válido
        if (!CPFValidator.isCPFValid(aluno.getCpf())) {
            throw new IllegalArgumentException("CPF inválido");
        }

        // Verifica se o CPF já existe na base de dados
        if (alunoRepository.findByCpf(aluno.getCpf()) != null) {
            throw new IllegalArgumentException("Aluno já cadastrado com esse CPF");
        }

        // Lógica para gerar RA, validar e-mail, etc.
        aluno.setRa(gerarRA(aluno)); // Você pode implementar o método para gerar RA conforme o enunciado

        return alunoRepository.save(aluno);
    }

    public Aluno validarLogin(String email, String senha) {
     Aluno aluno = alunoRepository.findByEmail(email);
        if (aluno != null && passwordEncoder.matches(senha, aluno.getSenha())) {
            return aluno;
        }
        return null;  // Se não encontrado ou senha incorreta
    }
    

private String gerarRA(Aluno aluno) {
        // Aqui você pode gerar o RA com base nas regras especificadas no enunciado
        String codigoInstituicao = "222";
        String anoCorrente = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
        String doisUltimosAno = anoCorrente.substring(2, 4);
        String semestre = "1"; // Pode ser "1" ou "2", dependendo do semestre atual
        String aleatorio = String.format("%03d", (int) (Math.random() * 1000));  // 3 números aleatórios
        String raBase = codigoInstituicao + doisUltimosAno + semestre + aleatorio;

        // Cálculo do dígito verificador
        int digitoVerificador = calcularDigitoVerificador(raBase);
        return raBase + digitoVerificador;
    }

    private int calcularDigitoVerificador(String raBase) {
        int multiplicacao = 1;
        for (char digito : raBase.toCharArray()) {
            multiplicacao *= Character.getNumericValue(digito);
        }
        int digitoVerificador = multiplicacao % 4;
        return digitoVerificador >= 10 ? 0 : digitoVerificador;
    }

    public Aluno obterAlunoPorCpf(String cpf) {
        return alunoRepository.findByCpf(cpf);  // Assume que o método findByCpf está corretamente implementado no repositório
    }
}