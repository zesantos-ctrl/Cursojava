package poo_avancado.interfaces.exercicio.model.service;

public interface PagamentoOnline {

    double taxaPagamento(double saldo);

    double interesse(double saldo, int meses);
}
