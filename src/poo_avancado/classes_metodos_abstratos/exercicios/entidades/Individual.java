package poo_avancado.classes_metodos_abstratos.exercicios.entidades;

public class Individual extends Contribuinte {

    private Double gastosSaude;

    public Individual(String nome, Double rendaAnual, Double gastosSaude) {
        super(nome, rendaAnual);
        this.gastosSaude = gastosSaude;
    }

    @Override
    public Double calcularImposto() {
        double taxa = getRendaAnual() < 2000.0 ? 0.15 : 0.25;
        return getRendaAnual() * taxa - gastosSaude * 0.50;
    }

}
