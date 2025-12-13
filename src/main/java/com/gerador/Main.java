package com.gerador;

import com.gerador.Model.FuncionamentoGerador;

import java.util.Scanner;

public class Main {
     static void main(String[] args) {
        FuncionamentoGerador funcionamentoGerador = new FuncionamentoGerador();

        Scanner ler = new Scanner(System.in);
        int tamanho = funcionamentoGerador.definirTamanho(ler);
        funcionamentoGerador.definirCaracteres(ler);
        String senha = funcionamentoGerador.gerarSenha(tamanho);
        System.out.println("Senha gerada: " + senha);

    }
}
