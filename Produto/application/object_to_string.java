package Produto.application;

import java.util.Scanner;
import Produto.entites.Produto;


class tostring {
    public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);
    /*object possui os seguintes metodos:e

GetClass - retorna um tipo de objeto.
equals - compaara se um objeto e igual ao outro.
hashcode - retorna o codigo hash do objeto
toString - objet o para string */




        System.out.print("digite os dados do produto. \n");
        Produto produto = new Produto();

        System.out.print("nome: ");
        produto.nome = ler.nextLine();

        System.out.print("Preco: ");
        produto.preco = ler.nextDouble();

        System.out.print("Quantidade: ");
        produto.quantidade = ler.nextInt();

        System.out.print("\n");

        System.out.println();
        System.out.print("Dados do Produto: " + produto);
        System.out.println();

        System.out.print("Produtos a entrar no estoque:  ");
        int quantidade = ler.nextInt();
        produto.adicionarEstoque(quantidade);

        System.out.println();
        System.out.print("Dados atualizados do Produto: " + produto);

        System.out.println();
        System.out.print("Produtos a retirar no estoque:  ");
        quantidade = ler.nextInt();
        produto.removerEstoque(quantidade);

        System.out.println();
        System.out.print("Dados atualizados do Produto: " + produto);



    }
    }












