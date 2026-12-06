package Exercicio_01.Aplicacao;

import Exercicio_01.Aplicacao.Entidades.produto;

import java.util.Scanner;

public class principal {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        produto x = new produto();
        System.out.println("Digite o nome do seu produto");
        x.nome = sc.nextLine();
        System.out.println("Digite o preço do seu produto");
        x.preco = sc.nextDouble();
        System.out.println("Digite a quantidade desse produto");
        x.quantidade = sc.nextInt();

        System.out.println(x);

        System.out.println("Entre com o numero de produtos pra adicionar no estoque: ");
        int quantidade = sc.nextInt();
        x.addProduto(quantidade);

        System.out.println(x);

        System.out.println("Entre com o numero de produtos pra remover no estoque: ");
        quantidade = sc.nextInt();
        x.removeProduto(quantidade);

        System.out.println(x);
        sc.close();
    }
}
