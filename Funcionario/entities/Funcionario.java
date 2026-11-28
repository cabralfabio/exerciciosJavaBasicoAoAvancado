package Funcionario.entities;

public class Funcionario {

    public  String nome;
    public double salario;
    public double imposto;


    public double salarioLiquido(){
        return this.salario - this.imposto;
    }


    public void aumentarSalario(double porcentagem){
         this.salario += this.salario * (porcentagem/100);
    }


    public String toString(){
        return String.format(
                "  %s, $ %.2f%n  ",
                 nome, salarioLiquido());
    }



}
