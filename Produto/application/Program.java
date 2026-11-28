package Produto.application;
import java.util.Scanner;
import Produto.entites.Produto;
import java.util.Locale;


public class Program {
    public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);


    System.out.print("digite os dados do produto. \n");
    Produto produto = new Produto();

    System.out.print("nome: ");
    produto.nome = ler.nextLine();

    System.out.print("Preco: ");
    produto.preco = ler.nextDouble();

    System.out.print("Quantidade: ");
    produto.quantidade = ler.nextInt();

    System.out.print("\n");

    System.out.println("Dados do Produto: \n" + "Nome: "+produto.nome + ", " +  "Preco: R$" +produto.preco + ", " + "Quantidade: " +produto.quantidade + ", " + "valor total do estoque: " + "R$"+ produto.valortotalestoque());
    System.out.print("\n");

    System.out.print("Digite a quantidade de produtos a entrar no estoque: ");
    produto.adicionarEstoque(5);
    System.out.print("\n");
    System.out.print("\n");
    System.out.println("Dados do Produto Atualizado: \n" + "Nome: "+produto.nome + ", " +  "Preco: R$" +produto.preco + ", " + "Quantidade: " +produto.quantidade + ", " + "valor total do estoque: " + "R$"+ produto.valortotalestoque());
    System.out.print("\n");
    System.out.print("\n");
    System.out.print("Digite a quantidade de produtos a remover do estoque: ");
    produto.removerEstoque(3);
    System.out.println("Dados do Produto Atualizado: \n" + "Nome: "+produto.nome + ", " +  "Preco: R$" +produto.preco + ", " + "Quantidade: " +produto.quantidade + ", " + "valor total do estoque: " + "R$"+ produto.valortotalestoque());




        ler.close();
    }
}
