package triangulo.entites; // pacote classes

public class Triangulo {  // NOme classe
    public double a; // Atributos classe
    public double b;
    public double c;

    public double area() {
        //POde seer usado em outros arquivos/ tipo de dado / nome do metodo /lista de parametros do metodoasa
        double p = (a + b + c) / 2.0;
                                                //} CORPO DO METODO.
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}


// Coesao. delegacao de atividades.