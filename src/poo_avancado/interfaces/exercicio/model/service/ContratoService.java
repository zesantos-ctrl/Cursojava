package poo_avancado.interfaces.exercicio.model.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import poo_avancado.interfaces.exercicio.model.entities.Contrato;
import poo_avancado.interfaces.exercicio.model.entities.Parcela;

public class ContratoService {

    private PagamentoOnline pagamentoOnline;

    public ContratoService(PagamentoOnline pagamentoOnline) {
        this.pagamentoOnline = pagamentoOnline;
    }

    public void processoContrato(Contrato contrato, int meses) {
        List<Parcela> parcelas = new ArrayList<>();
        double valorParcela = contrato.getTotalContrato() / meses;

        for(int i = 1; i <= meses; i++) {
            LocalDate vencimento = contrato.getDataContrato().plusMonths(i);
            double comJuros = valorParcela + pagamentoOnline.interesse(valorParcela, i);
            double total = comJuros + pagamentoOnline.taxaPagamento(comJuros);
            contrato.addParcelas(new Parcela(vencimento, total));
        }
    }
}
