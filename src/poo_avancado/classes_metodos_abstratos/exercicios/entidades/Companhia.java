package poo_avancado.classes_metodos_abstratos.exercicios.entidades;

public class Companhia extends Contribuinte {
    private int numFunc;

    public Companhia(String nome, Double rendaAnual, int numFunc) {
        super(nome, rendaAnual);
        this.numFunc = numFunc;
    }

    @Override
    public Double calcularImposto() {
        double taxa = numFunc > 10 ? 0.14 : 0.16;
        return getRendaAnual() * taxa;
    }
}
