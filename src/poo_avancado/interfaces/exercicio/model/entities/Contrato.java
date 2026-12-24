package poo_avancado.interfaces.exercicio.model.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Contrato {

    private int numeroContrato;
    private LocalDate dataContrato;
    private Double totalContrato;
    private List<Parcela> parcelas = new ArrayList<>();

    public Contrato(LocalDate dataContrato, int numeroContrato, Double totalContrato) {
        this.dataContrato = dataContrato;
        this.numeroContrato = numeroContrato;
        this.totalContrato = totalContrato;
    }

    public int getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(int numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public LocalDate getDataContrato() {
        return dataContrato;
    }

    public void setDataContrato(LocalDate dataContrato) {
        this.dataContrato = dataContrato;
    }

    public Double getTotalContrato() {
        return totalContrato;
    }

    public void setTotalContrato(Double totalContrato) {
        this.totalContrato = totalContrato;
    }

    public List<Parcela> getParcelas() {
        return parcelas;
    }

    public void addParcelas(Parcela parcela) {
        parcelas.add(parcela);
    }

}
