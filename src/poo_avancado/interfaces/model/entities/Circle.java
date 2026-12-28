package poo_avancado.interfaces.model.entities;

import poo_avancado.classes_metodos_abstratos.entidades.Shape;
import poo_avancado.classes_metodos_abstratos.entidades.enums.Color;

public class Circle extends AbstractShape {
    private Double radius;

    public Circle(Color color, Double radius) {
        super(color);
        this.radius = radius;
    }

    public Double getRadius() {
        return radius;
    }

    public void setRadius(Double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
