package Exercicio_04.AplicacaoNotas;

import Exercicio_04.AplicacaoNotas.Entidades.notas;

import java.util.Scanner;

public class principal {
    static void main() {
        Scanner sc = new Scanner(System.in);

        notas x = new notas();
        System.out.println("Digite o nome do aluno");
        x.nome = sc.nextLine();
        System.out.println("Digite a primeira nota dele");
        x.n1 = sc.nextDouble();
        while (x.n1 < 0 || x.n1 > 30){
            System.out.println("Digite uma nota válida, (0 a 30)");
            x.n1= sc.nextDouble();
        }
        System.out.println("Digite a segunda nota dele");
        x.n2 = sc.nextDouble();
        while (x.n2 < 0 || x.n2 > 35){
            System.out.println("Digite uma nota válida, (0 a 35)");
            x.n2= sc.nextDouble();
        }
        System.out.println("Digite a terceira nota dele");
        x.n3 = sc.nextDouble();
        while (x.n3 < 0 || x.n3 > 35){
            System.out.println("Digite uma nota válida, (0 a 35)");
            x.n3= sc.nextDouble();
        }

        System.out.println("Nota final " + x.mediaNotas());
        sc.close();
    }
}
