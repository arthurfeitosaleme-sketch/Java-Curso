package Exercicio_06.AplicacaoBanco.Entidades;

public class banco {
    private int conta;
    private String nome;
    private double saldo;

    public banco(int conta, String nome) {
        this.conta = conta;
        this.nome = nome;

    }

    public banco(int conta, String nome, double depositoInicial) {
        this.conta = conta;
        this.nome = nome;
        deposito(depositoInicial);
    }

    public banco() {
    }

    public int getConta() {
        return conta;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public void deposito(double valor){
        if(valor >0){
            this.saldo += valor;
        }
    }

    public void saque(double valor){
        if(valor >0){
            this.saldo = (saldo - valor) - 5;
        }
    }

    public String toString() {
        return String.format("Conta %d, Titular: %s, Saldo: $ %.2f", conta, nome, saldo);
    }
}
