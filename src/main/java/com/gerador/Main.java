package com.gerador;

import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.Toolkit;
import java.security.SecureRandom;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SecureRandom random = new SecureRandom();

        String maisculas = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String minusculas = "abcdefghijklmnopqrstuvwxyz";
        String digitos = "0123456789";
        String simbolos = "!@#$%^&*()-_=+[]{}|;:,.<>?/";
        String chars = "";

        Scanner ler = new Scanner(System.in);

        int tamanho = 0;
        while (true) {
            System.out.print("Digite o tamanho da senha: ");
            try {
                tamanho = ler.nextInt();
                if (tamanho > 0) break;
                System.out.println("Tamanho deve ser maior que zero.");
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                ler.next();
            }
        }

        int opcao = 0;
        while (true) {
            System.out.print(
                    "Quais caracteres voce quer na senha ?\n" +
                            "1. Apenas letras maiusculas\n" +
                            "2. Letras maiusculas e minusculas\n" +
                            "3. Letras e digitos\n" +
                            "4. Letras, digitos e simbolos\n" +
                            "Escolha uma opcao (1-4): "
            );
            try {
                opcao = ler.nextInt();
                if (opcao == 1) {
                    chars = maisculas;
                    break;
                } else if (opcao == 2) {
                    chars = maisculas + minusculas;
                    break;
                } else if (opcao == 3) {
                    chars = maisculas + minusculas + digitos;
                    break;
                } else if (opcao == 4) {
                    chars = maisculas + minusculas + digitos + simbolos;
                    break;
                } else {
                    System.out.println("Opcao invalida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite um número entre 1 e 4.");
                ler.next();
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tamanho; i++) {
            int index = random.nextInt(chars.length());
            sb.append(chars.charAt(index));
        }

        System.out.println("Senha Gerada: " + sb.toString());
        ler.close();
    }
}
