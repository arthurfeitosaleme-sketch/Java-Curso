package Exercicio_07.AplicacaoEstoque.Entidades;

public class estoque {
    private int cod;
    private String nome;
    private double preco;
    private int quantidade;

    public estoque(){

    }

    public estoque(int cod, String nome, double preco, int depositoInicial) {
        this.cod = cod;
        this.nome = nome;
        this.preco = preco;
        addQuantidade(depositoInicial);
    }

    public estoque(int cod, String nome, double preco) {
        this.cod = cod;
        this.nome = nome;
        this.preco = preco;
    }

    public int getCod(){
        return cod;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void addQuantidade(int valor){
        if(valor >0){
            this.quantidade += valor;
        }
    }

    public void delQuantidade(int valor){
        if (valor > 0 && valor <= quantidade){
            this.quantidade -= valor;
        } else {
            System.out.println("Operação invalida");
        }
    }

    public double totalValor(){
       return preco * quantidade;
    }

    public String toString() {
        return  "Produto: " + cod +
                ",  '" + nome +
                ", preço: " + preco +
                ", quantidade: " + quantidade +
                ", total: " + totalValor();
    }
}
