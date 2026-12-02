package enumeracoes_composicao.exercicio.entities;


import poo_basico.enumeracoes_composicao.exercicio.entities.Departamento;
import poo_basico.enumeracoes_composicao.exercicio.entities.HourContract;
import poo_basico.enumeracoes_composicao.exercicio.entities.enums.WorkerLevel;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Worker {

    private String nome;
    private WorkerLevel level;
    private Double baseSalary;

    private Departamento departamento;
    private List<HourContract> contract = new ArrayList<>();

    public Worker() {
    }

    public Worker(String nome, WorkerLevel level, Double baseSalary, Departamento departamento) {
        this.nome = nome;
        this.level = level;
        this.baseSalary = baseSalary;
        this.departamento = departamento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public WorkerLevel getLevel() {
        return level;
    }

    public void setLevel(WorkerLevel level) {
        this.level = level;
    }

    public Double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public List<HourContract> getContract() {
        return contract;
    }

    public void addContract(HourContract contracts) {
        contract.add(contracts);
    }

    public void removeContract(HourContract contracts) {
        contract.remove(contracts);
    }

    public double income(int year, int month) {
        double sum = baseSalary;
        Calendar cal = Calendar.getInstance();
        for (HourContract c : contract) {
            cal.setTime(c.getDate());
            int c_year = cal.get(Calendar.YEAR);
            int c_month = cal.get(Calendar.MONTH);
            if (year == c_year && month == c_month) {
                sum += c.totalValues();
            }
        }
        return sum;
    }
}
