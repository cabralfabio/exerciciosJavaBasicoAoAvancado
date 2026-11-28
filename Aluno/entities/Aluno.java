package Aluno.entities;

public class Aluno {
    public String nome;
    public double nota1;
    public double nota2;
    public double nota3;
    public double notaMaxima;


    public double notaFinal() {
        return nota1 + nota2 + nota3;
    }

    public boolean aprovado() {
        return notaFinal() >= 60.0;
    }

    public double pontosFaltantes() {
        if (aprovado()) {
            return 0.0;
        }
        return 60.0 - notaFinal();
    }


    public String toString() {
        String texto = String.format("FINAL GRADE = %.2f%n", notaFinal());

        if (aprovado()) {
            texto += "PASS";
        } else {
            texto += String.format("FAILED%nMISSING %.2f POINTS", pontosFaltantes());
        }
        return texto;
    }
}


