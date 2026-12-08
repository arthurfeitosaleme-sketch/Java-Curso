package Exercicio_05.AplicacaoMembrosEstaticos.Utilidades;

public class calculo {
    public static final double IMPOSTO = 0.06;

    public static double conversao(Double dolar, Double quantidade){
        return (dolar*quantidade) * (1+IMPOSTO);
    }

}
