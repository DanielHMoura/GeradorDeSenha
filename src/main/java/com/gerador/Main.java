package com.gerador;

import com.gerador.Model.FuncionamentoGerador;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FuncionamentoGerador funcionamentoGerador = new FuncionamentoGerador();

        Scanner ler = new Scanner(System.in);
        int tamanho = funcionamentoGerador.definirTamanho(ler);
        int caracteres = funcionamentoGerador.definirCaracteres(ler);
        String senha = funcionamentoGerador.gerarSenha(tamanho);
        System.out.println("Senha gerada: " + senha);

    }
}
