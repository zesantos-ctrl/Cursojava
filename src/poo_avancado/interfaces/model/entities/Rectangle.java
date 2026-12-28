package poo_avancado.interfaces.model.entities;

import poo_avancado.classes_metodos_abstratos.entidades.enums.Color;

public class Rectangle extends AbstractShape {

    private Double width;
    private Double height;


    public Rectangle(Color color, Double width, Double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    public Double getWidth() {
        return width;
    }

    public void setWidth(Double width) {
        this.width = width;
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }
}
