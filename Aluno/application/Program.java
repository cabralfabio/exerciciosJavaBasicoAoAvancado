package Aluno.application;

import Aluno.entities.Aluno;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner input = new Scanner(System.in);
        Aluno aluno = new Aluno();

        aluno.nome = input.nextLine();
        aluno.nota1 = input.nextDouble();
        aluno.nota2 = input.nextDouble();
        aluno.nota3 = input.nextDouble();

        System.out.println(aluno);

        input.close();
    }
}

