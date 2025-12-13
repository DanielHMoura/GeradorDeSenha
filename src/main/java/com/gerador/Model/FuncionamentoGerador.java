package com.gerador.Model;

import org.jetbrains.annotations.NotNull;

import java.security.SecureRandom;
import java.util.Scanner;

public class FuncionamentoGerador {
    private final SecureRandom random = new SecureRandom();

    private final String maisculas = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private final String minusculas = "abcdefghijklmnopqrstuvwxyz";
    private final String digitos = "0123456789";
    private final String simbolos = "!@#$%^&*()-_=+[]{}|;:,.<>?/";
    private String chars = "";

    public int definirTamanho(@NotNull Scanner ler) {
        int tamanho;
        while (true) {
            System.out.print("Digite o tamanho da senha: ");
            String linha = ler.nextLine().trim();
            try {
                tamanho = Integer.parseInt(linha);
                if (tamanho > 0) {
                    return tamanho;
                } else {
                    System.out.println("Tamanho deve ser maior que zero.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    public int definirCaracteres(@NotNull Scanner ler) {
        int opcao;
        while (true) {
            System.out.print(
                    "Quais caracteres voce quer na senha ?\n" +
                            "1. Apenas letras maiusculas\n" +
                            "2. Letras maiusculas e minusculas\n" +
                            "3. Letras e digitos\n" +
                            "4. Letras, digitos e simbolos\n" +
                            "Escolha uma opcao (1-4): "
            );
            String linha = ler.nextLine().trim();
            try {
                opcao = Integer.parseInt(linha);
                switch (opcao) {
                    case 1 -> { chars = maisculas; return opcao; }
                    case 2 -> { chars = maisculas + minusculas; return opcao; }
                    case 3 -> { chars = maisculas + minusculas + digitos; return opcao; }
                    case 4 -> { chars = maisculas + minusculas + digitos + simbolos; return opcao; }
                    default -> System.out.println("Opcao invalida. Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número entre 1 e 4.");
            }
        }
    }

    public String gerarSenha(int tamanho) {
        if (tamanho <= 0) {
            throw new IllegalArgumentException("Tamanho deve ser maior que zero.");
        }
        if (chars == null || chars.isEmpty()) {
            chars = maisculas;
        }

        StringBuilder senha = new StringBuilder(tamanho);
        for (int i = 0; i < tamanho; i++) {
            int index = random.nextInt(chars.length());
            senha.append(chars.charAt(index));
        }
        return senha.toString();
    }
}
