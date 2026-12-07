package poo_avancado.classes_metodos_abstratos.entidades;

import poo_avancado.classes_metodos_abstratos.entidades.enums.Color;

public class Circulo extends Shape {

    private Double raio;

    public Circulo() {
        super();
    }

    public Circulo(Color color, Double raio) {
        super(color);
        this.raio = raio;
    }

    @Override
    public double area() {
        return Math.PI * raio * raio;
    }

    public Double getRaio() {
        return raio;
    }

    public void setRaio(Double raio) {
        this.raio = raio;
    }

}
