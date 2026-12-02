package java_avancado.herenca_polimorfismo.entities;

public class Buisnessaccount extends Acount {

    private Double loanLimit;

    public Buisnessaccount() {
        super();
    }

    public Buisnessaccount(Integer numbre, String holder, double balance, Double loanLimit) {
        super(numbre, holder, balance);
        this.loanLimit = loanLimit;
    }

    public Double getLoanLimit() {
        return loanLimit;
    }

    public void setLoanLimit(Double loanLimit) {
        this.loanLimit = loanLimit;
    }

    public void loan(double amount) {
        if (amount <= loanLimit) {
            deposit(amount);
        }
    }

}
