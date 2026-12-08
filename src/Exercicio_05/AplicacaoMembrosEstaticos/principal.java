package Exercicio_05.AplicacaoMembrosEstaticos;

import Exercicio_05.AplicacaoMembrosEstaticos.Utilidades.calculo;

import java.util.Scanner;

public class principal {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor do Dolar: ");
        double dolar = sc.nextDouble();
        System.out.println("Digite a quantidade de dolar: ");
        double quantidade = sc.nextDouble();

        double resultado = calculo.conversao(dolar, quantidade);
        System.out.println("valor em real: " + resultado);

        sc.close();
    }
}
