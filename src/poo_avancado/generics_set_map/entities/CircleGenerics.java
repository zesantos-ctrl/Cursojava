package poo_avancado.generics_set_map.entities;

import poo_avancado.interfaces.model.entities.Circle;

public class CircleGenerics implements ShapeGenerics {
    private double radius;

    public CircleGenerics(double radius) {
        super();
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
