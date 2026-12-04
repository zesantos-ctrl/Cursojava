package poo_basico.enumeracoes_composicao.exercicios.entidades;

import java.util.Date;

public class HourContract {

    private Date date;
    private Double valuePrHour;
    private Integer hours;

    public HourContract() {
    }

    public HourContract(Date date, Integer hours, Double valuePrHour) {
        this.date = date;
        this.hours = hours;
        this.valuePrHour = valuePrHour;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Double getValuePrHour() {
        return valuePrHour;
    }

    public void setValuePrHour(Double valuePrHour) {
        this.valuePrHour = valuePrHour;
    }

    public Integer getHours() {
        return hours;
    }

    public void setHours(Integer hours) {
        this.hours = hours;
    }

    public double totalValues() {
        return valuePrHour * hours;
    }

}
