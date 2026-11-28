package Funcionario.application;
import java.util.Locale;
import Funcionario.entities.Funcionario;
import java.util.Scanner ;

public class Program {
    public static void main(){

        Locale.setDefault(new Locale("pt", "br"));
        Scanner input = new Scanner(System.in);

        Funcionario funcionario = new Funcionario();

        System.out.print("Digite o nome do funcionario: ");
        funcionario.nome = input.nextLine();


        System.out.print("Digite o Salario bruto do funcionario: ");
        funcionario.salario = input.nextDouble();

        System.out.print("Digite o Imposto do funcionario: ");
        funcionario.imposto = input.nextDouble();

        System.out.println();
        System.out.print("Empregado: "+ funcionario);

        System.out.println();
        System.out.print("Coloque uma porcentagem de aumento do salario do funcionario:  ");
        double porcentagem = input.nextDouble();
        funcionario.aumentarSalario(porcentagem);

        System.out.println();
        System.out.print("Dados atualizados:  \n");
        System.out.printf(funcionario.toString());




        input.close();

    }
}
