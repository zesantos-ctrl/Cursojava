package java_avancado.herenca_polimorfismo.entities;

public class Acount {

    private Integer numbre;
    private String holder;
    private double balance;

    public Acount() {
    }

    public Acount(Integer numbre, String holder, double balance) {
        this.numbre = numbre;
        this.holder = holder;
        this.balance = balance;
    }

    public Integer getNumbre() {
        return numbre;
    }

    public void setNumbre(Integer numbre) {
        this.numbre = numbre;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public double getBalance() {
        return balance;
    }

    public void withDraw(double amount) {
        balance -= amount;
    }

    public void deposit(double amount) {
        balance += amount;
    }
}
