package Exercicio_01.Aplicacao.Entidades;

public class produto {
    public String nome;
    public Double preco;
    public int quantidade;

    public double totalValor(){
        return  preco * quantidade;
    }

    public void addProduto(int quantidade){
        this.quantidade += quantidade;
    }

    public void removeProduto(int quantidade){
        this.quantidade -= quantidade;
    }

    public String toString(){
        return nome + " " + quantidade + " " + preco + " " +  totalValor();
    }


}
