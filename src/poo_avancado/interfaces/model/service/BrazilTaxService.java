package poo_avancado.interfaces.model.service;

public class BrazilTaxService implements TaxService{

    public double tax(double amount) {
        if (amount <= 100.0) {
            return amount * 0.2;
        } else {
            return amount * 0.15;
        }
    }

    @Override
    public Double tax(Double amount) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'tax'");
    }
}
