package Exercicio_03.AplicacaoSalario;

import Exercicio_03.AplicacaoSalario.Entidades.salario;

import java.util.Scanner;

public class principal {
    static void main() {
        Scanner sc = new Scanner(System.in);

        salario x = new salario();
        System.out.println("Digite seu nome: ");
        x.nome = sc.nextLine();
        System.out.println("Digite seu salario bruto: ");
        x.salarioBruto = sc.nextDouble();
        System.out.println("Digite a taxa descontada: ");
        x.taxa = sc.nextDouble();

        System.out.println(x);

        System.out.println("Digite a porcentagem que vai aumentar");
        double porcentagem = sc.nextDouble();
        x.aumentoSalario(porcentagem);

        System.out.println(x);

        sc.close();
    }
}
