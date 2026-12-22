package java_moderno.arquivo.exercicio.enitities;

public class Produto {

    private String nome;
    private double preco;
    private Integer qtd;

    public Produto(String nome, double preco, Integer qtd) {
        this.nome = nome;
        this.preco = preco;
        this.qtd = qtd;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Integer getQtd() {
        return qtd;
    }

    public void setQtd(Integer qtd) {
        this.qtd = qtd;
    }

    public double total() {
        return preco * total();
    }
}
