package Exercicio_06.AplicacaoBanco;

import Exercicio_06.AplicacaoBanco.Entidades.banco;

import java.util.Scanner;

public class principal {
    static void main() {
        Scanner sc = new Scanner(System.in);

        banco contaBancaria;

        System.out.println("Digite o numero da sua conta: ");
        int conta = sc.nextInt();
        sc.nextLine();
        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();
        System.out.println("Deseja fazer um depósito inicial ?");
        char escolha = sc.next().charAt(0);

        if(escolha == 'y'){
            System.out.println("Digite o valor do depósito inicial? ");
            double deposito = sc.nextDouble();
            contaBancaria = new banco(conta,nome, deposito);
        } else {
            contaBancaria = new banco(conta,nome);
        }

        System.out.println("Dados da conta:");
        System.out.println(contaBancaria);

        System.out.println("Digite um valor para depósito: ");
        contaBancaria.deposito(sc.nextDouble());
        System.out.println("Dados da conta atualizados:");
        System.out.println(contaBancaria);

        System.out.println("Digite um valor para saque: ");
        contaBancaria.saque(sc.nextDouble());
        System.out.println("Dados da conta atualizados:");
        System.out.println(contaBancaria);

        sc.close();
    }
}
