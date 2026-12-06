package Exercicio_03.AplicacaoSalario.Entidades;

public class salario {
   public String nome;
   public Double salarioBruto;
   public Double taxa;

   public double salarioLiquido(){
       return salarioBruto-taxa;
   }

   public void aumentoSalario(double porcentagem){
        salarioBruto = salarioBruto * (1 + (porcentagem / 100.0));
   }

   public String toString(){
       return nome + " " + salarioLiquido();
   }
}
