package poo_avancado.heranca_polimorfismo.exercicios.fixacao.entidades;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import poo_avancado.herenca_polimorfismo.exerciciofixacao.entities.Product;

import poo_avancado.heranca_polimorfismo.exercicios.fixacao.entidades.Product;

public class UsedProduct extends Product {

    private LocalDate manufactureDate;


    public UsedProduct() {
        super();
    }

    public UsedProduct(String nome, Double preco, LocalDate manufactureDate) {
        super(nome, preco);
        this.manufactureDate = manufactureDate;
    }

    @Override
    public String priceTag() {
        return getNome()
                + " (used) $ "
                + String.format("%.2f", getPreco())
                + " (Manufacture date: "
                + manufactureDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                + ")";
    }

    public LocalDate getManufactureDate() {
        return manufactureDate;
    }

    public void setManufactureDate(LocalDate manufactureDate) {
        this.manufactureDate = manufactureDate;
    }


}
