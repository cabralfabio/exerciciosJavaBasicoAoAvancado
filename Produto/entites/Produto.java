package Produto.entites;

public class Produto {
    public String nome;
    public double preco;
    public int quantidade;

    public double valortotalestoque(){
        return this.preco*this.quantidade;
    }

   public void adicionarEstoque(int quantidade){
         this.quantidade += quantidade;  // void nao tem return
   }

   public void removerEstoque(int quantidade){
         this.quantidade -= quantidade; // void nao tem return
   }


   public String toString() {
    return nome
            + ", $"
            + String.format("%.2f", preco)
            +", "
            +"Quantidade: "
            + quantidade
            + ",  total: $"
            + String.format("%.2f", valortotalestoque());
   }

}
