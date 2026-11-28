
package Retangulo.entites;


public class retangulo {
    public double altura;
    public double largura;

    public double area (){
            return largura * altura;
    }

    public double perimetro(){
        return 2*(largura + altura);
    }

    public double diagonal(){
        return Math.sqrt(Math.pow(altura,2) +  Math.pow(largura,2));


    }

    public String toString(){
        return String.format(
                "area: %.2f%nPerimetro: %.2f%n Diagonal: %.3f%n",
                area(), perimetro(), diagonal()
        );
    }
}
