package poo_avancado.interfaces.exercicio.model.service;

public class Paypal implements PagamentoOnline {

    @Override
    public double taxaPagamento(double saldo) {
        return saldo * 0.02;
    }

    @Override
    public double interesse(double saldo, int meses) {
        return saldo * 0.01 * meses;
    }
}
