package Exercicio_07.AplicacaoEstoque;

import Exercicio_07.AplicacaoEstoque.Entidades.estoque;

import java.util.Scanner;

public class principal {
    static void main() {
        Scanner sc = new Scanner(System.in);
        estoque Estoque;

        System.out.println("Digite o código do produto: ");
        int cod = sc.nextInt();
        sc.nextLine();
        System.out.println("Digite o nome do produto: ");
        String nome = sc.nextLine();
        System.out.println("Digite o preço unitário: ");
        double preco = sc.nextDouble();
        System.out.println("Existe estoque inicial? (y/n): ");
        char escolha = sc.next().charAt(0);

        if(escolha == 'y'){
            System.out.println("Informe o estoque inicial: ");
            int depositoInicial = sc.nextInt();
            sc.nextLine();
            Estoque = new estoque(cod, nome, preco, depositoInicial);
        } else {
            Estoque = new estoque(cod, nome, preco);
        }

        System.out.println("Dados do estoque:");
        System.out.println(Estoque);

        System.out.println("Digite um valor para depósito: ");
        Estoque.addQuantidade(sc.nextInt());
        sc.nextLine();
        System.out.println("Dados da conta atualizados:");
        System.out.println(Estoque);

        System.out.println("Digite um valor para remover do estoque: ");
        Estoque.delQuantidade(sc.nextInt());
        sc.nextLine();
        System.out.println("Dados da conta atualizados:");
        System.out.println(Estoque);
        sc.close();
    }
}
