package Exercicio_02.AplicacaoArea;

import Exercicio_02.AplicacaoArea.Entidades.retangulo;

import java.util.Scanner;

public class principal {
    public static void  main(String[] args){
        Scanner sc = new Scanner(System.in);

        retangulo x = new retangulo();
        System.out.println("Digite a altura do retangulo: ");
        x.altura = sc.nextDouble();

        System.out.println("Digite a largura do retangulo: ");
        x.largura = sc.nextDouble();

        System.out.println("Essa é área do retangulo " + x.calculoArea());
        System.out.println("Essa é o perimetro do retangulo " + x.perimetro());

        sc.close();
    }

}
