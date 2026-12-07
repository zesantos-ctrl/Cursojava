package poo_avancado.heranca_polimorfismo.exercicios.resolvido.entidades;

public class Employee {

    private String name;
    private Integer hours;
    private Double valuePerHours;

    public Employee() {
    }

    public Employee(String name, Integer hours, Double valuePerHours) {
        this.name = name;
        this.hours = hours;
        this.valuePerHours = valuePerHours;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getHors() {
        return hours;
    }

    public void setHors(Integer hours) {
        this.hours = hours;
    }

    public Double getValuePerHours() {
        return valuePerHours;
    }

    public void setValuePerHours(Double valuePerHours) {
        this.valuePerHours = valuePerHours;
    }

    public double payment() {
        return hours * valuePerHours;
    }
}
