package poo_basico.introducao.entidades;

public class Produto {

    public String nome;
    public double preco;
    public int quantidade;

    public double totalEmEstoque() {
        return preco * quantidade;
    }

    public void addProduto(int quantidade) {
        this.quantidade += quantidade;
    }

    public void removerProdutos(int quantidade) {
        this.quantidade -= quantidade;
    }

    @Override
    public String toString() {
        return nome
                + ", R$"
                + String.format("%.2f%n", preco)
                + ", "
                + quantidade
                + " unidade(s), Total: R$ "
                + String.format("%.2f", totalEmEstoque());
    }
}
