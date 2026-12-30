package poo_avancado.generics_set_map.aplicacao;

import poo_avancado.generics_set_map.entities.CircleGenerics;
import poo_avancado.generics_set_map.entities.RectangleGenerics;
import poo_avancado.generics_set_map.entities.ShapeGenerics;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        List<ShapeGenerics> myShapes = new ArrayList<>();

        myShapes.add(new RectangleGenerics(3.0, 2.0));
        myShapes.add(new CircleGenerics(2.0));

        System.out.printf("Total area: %.2f", totalArea(myShapes));
    }

    public static double totalArea(List<? extends ShapeGenerics> list) {
        double sum = 0.0;
        for (ShapeGenerics s : list) {
            sum += s.area();
        }
        return sum;
    }
}

