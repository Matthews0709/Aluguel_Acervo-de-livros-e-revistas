package com.fateczl.acervo.util;

public class CPFValidator {

    public static boolean isCPFValid(String cpf) {
        // Remove os caracteres não numéricos
        cpf = cpf.replaceAll("[^0-9]", "");
        
        // Verifica se tem exatamente 11 caracteres
        if (cpf.length() != 11) {
            return false;
        }

        // Verifica se todos os números são iguais (ex: 111.111.111-11)
        if (cpf.equals("00000000000") || cpf.equals("11111111111") || cpf.equals("22222222222")
                || cpf.equals("33333333333") || cpf.equals("44444444444") || cpf.equals("55555555555")
                || cpf.equals("66666666666") || cpf.equals("77777777777") || cpf.equals("88888888888")
                || cpf.equals("99999999999")) {
            return false;
        }

        int soma = 0;
        int peso = 10;
        
        // Calcula o primeiro dígito verificador
        for (int i = 0; i < 9; i++) {
            soma += Integer.parseInt(String.valueOf(cpf.charAt(i))) * peso--;
        }
        
        int resto = soma % 11;
        if (resto < 2) {
            if (Integer.parseInt(String.valueOf(cpf.charAt(9))) != 0) {
                return false;
            }
        } else {
            if (Integer.parseInt(String.valueOf(cpf.charAt(9))) != (11 - resto)) {
                return false;
            }
        }
        
        // Calcula o segundo dígito verificador
        soma = 0;
        peso = 11;
        for (int i = 0; i < 10; i++) {
            soma += Integer.parseInt(String.valueOf(cpf.charAt(i))) * peso--;
        }
        
        resto = soma % 11;
        if (resto < 2) {
            if (Integer.parseInt(String.valueOf(cpf.charAt(10))) != 0) {
                return false;
            }
        } else {
            if (Integer.parseInt(String.valueOf(cpf.charAt(10))) != (11 - resto)) {
                return false;
            }
        }

        return true;
    }
}
