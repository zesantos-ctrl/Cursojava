package poo_avancado.interfaces.model.entities;

public class Funcionario implements Comparable<Funcionario> {
    private String name;
    private Double salario;

    public Funcionario(String name, Double salario) {
        this.name = name;
        this.salario = salario;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    @Override
    public int compareTo(Funcionario other) {
        return salario.compareTo(other.getSalario());
    }
}
