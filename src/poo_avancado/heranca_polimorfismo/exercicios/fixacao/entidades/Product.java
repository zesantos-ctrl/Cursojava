package poo_avancado.heranca_polimorfismo.exercicios.fixacao.entidades;

public class Product {

    private String nome;
    private Double preco;

    public Product() {
    }

    public Product(String nome, Double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public String priceTag() {
        return nome + " $" + String.format("%.2f", preco);
    }


}
