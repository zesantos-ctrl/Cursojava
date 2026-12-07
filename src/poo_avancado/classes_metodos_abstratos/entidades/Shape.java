package poo_avancado.classes_metodos_abstratos.entidades;

import poo_avancado.classes_metodos_abstratos.entidades.enums.Color;

public abstract class Shape {

    private Color color;

    public Shape() {
    }

    public Shape(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    // método abstrato, que não tem implementação, apenas a assinatura do método
    public abstract double area();

}
