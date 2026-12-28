package poo_avancado.interfaces.model.entities;

import poo_avancado.classes_metodos_abstratos.entidades.enums.Color;
import poo_avancado.interfaces.model.enums.Shape;

public abstract class AbstractShape implements Shape {

    private Color color;

    public AbstractShape(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}
