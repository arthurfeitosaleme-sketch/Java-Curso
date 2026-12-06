package Exercicio_02.AplicacaoArea.Entidades;

public class retangulo {
    public double altura;
    public double largura;

    public double calculoArea(){
        return altura*largura;
    }

    public double perimetro(){
        return (altura*2) + (largura*2);
    }

}
