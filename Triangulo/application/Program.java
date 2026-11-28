package triangulo.application;

import java.util.Locale;
import java.util.Scanner;

import triangulo.entites.Triangulo;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner input = new Scanner(System.in);

        Triangulo x, y;
        x = new Triangulo();
        y = new Triangulo();

        System.out.println("Digite os valores dos tamanos do triangulo x: ");
        x.a = input.nextDouble();
        x.b = input.nextDouble();
        x.c = input.nextDouble();

        System.out.println("Digite os valores dos tamanos do triangulo y: ");
        y.a = input.nextDouble();
        y.b = input.nextDouble();
        y.c = input.nextDouble();

        double areaX = x.area();

        double areaY =  y.area();

        System.out.printf("Area de X = %.4f%n", areaX);
        System.out.printf("Area de Y = %.4f%n", areaY);

        if (areaX > areaY) {
            System.out.println("Maior area: X");
        } else {
            System.out.println("Maior area: Y");
        }

        input.close();
    }
}