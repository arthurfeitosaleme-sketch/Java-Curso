package Exercicio_04.AplicacaoNotas.Entidades;

public class notas {
    public String nome;
    public Double n1;
    public Double n2;
    public Double n3;

    public String mediaNotas(){
        double media = n1 + n2 + n3;
        if( media >= 60){
            return "Aprovado";
        } else {
            double faltam = media - 60;
            return  media + "Reprovado, faltam " + faltam + " pontos";
        }
    }
}
