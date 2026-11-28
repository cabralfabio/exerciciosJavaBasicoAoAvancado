package Retangulo.application;
import Retangulo.entites.retangulo ;
import java.util.Scanner;


public class Program {
    static void main(String[] args){
        Scanner input = new Scanner(System.in);
        retangulo retangulo = new retangulo();


        System.out.println("Digite o altura do retangulo: ");
        retangulo.altura = input.nextDouble();


        System.out.print("Digite o base do retangulo: ");
        retangulo.largura = input.nextDouble();

        System.out.println();
        System.out.print("Area do retangulo: ");

        System.out.println();
        System.out.print("Perimetro do retangulo: ");

        System.out.println();
        System.out.print("Diagonal do retangulo: ");

        input.close();
    }
}
