package java_avancado.exerciciofixacao.entities;

import java.util.Date;

public class UsedProduct extends Product {

    private Date manufactureDate;

    public UsedProduct() {
        super();
    }

    public UsedProduct(String nome, Double preco, Date manufactureDate) {
        super(nome, preco);
        this.manufactureDate = manufactureDate;
    }

    @Override
    public String priceTag() {
        return getPreco() + "(manufacture date: " + manufactureDate + ")";
    }

    public Date getManufactureDate() {
        return manufactureDate;
    }

    public void setManufactureDate(Date manufactureDate) {
        this.manufactureDate = manufactureDate;
    }

}
