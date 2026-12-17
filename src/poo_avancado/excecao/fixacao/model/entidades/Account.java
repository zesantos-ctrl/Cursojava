package poo_avancado.excecao.fixacao.model.entidades;

import poo_avancado.excecao.fixacao.model.nyException.DomainException;

public class Account {
    private Integer number;
    private String holder;
    private Double balance;
    private Double withDrawLimit;

    public Account() {
    }

    public Account(Integer number, String holder, Double balance, Double withDrawLimit) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withDrawLimit = withDrawLimit;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public Double getWithDrawLimit() {
        return withDrawLimit;
    }

    public void deposit(Double amount) {
        balance += amount;
    }

    public void withDraw(Double amount) {
        withDrawLimit(amount);
        balance -= amount;
    }

    private void withDrawLimit(Double amount) throws DomainException {
        if (amount > getWithDrawLimit()) {
            throw new DomainException("Error de saque: A quantia execede olimite de saque");
        } else if (amount > getBalance()) {
            throw new DomainException("Erro de saque: Saldo insuficiente");
        }

    }

    @Override
    public String toString() {
        return "number: "
                + number
                + ", holder:  "
                + holder
                + ", balance:  "
                + balance
                + ", withDrawLimit:  "
                + withDrawLimit;
    }
}
