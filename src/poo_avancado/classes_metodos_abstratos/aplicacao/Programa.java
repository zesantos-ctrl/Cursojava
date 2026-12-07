package poo_avancado.classes_metodos_abstratos.aplicacao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import poo_avancado.classes_metodos_abstratos.entidades.Circulo;
import poo_avancado.classes_metodos_abstratos.entidades.Retangulo;
import poo_avancado.classes_metodos_abstratos.entidades.Shape;
import poo_avancado.classes_metodos_abstratos.entidades.enums.Color;

public class Programa {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        List<Shape> list = new ArrayList<>();

        System.out.print("Insira o numero de shapes: ");
        int n = teclado.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Shape #" + (i + 1) + " data:");
            System.out.print("Retangulo ou Ciculo (r/c)?");
            char ch = teclado.next().charAt(0);
            System.out.print("Color (BLACK/BLUE/RED): ");
            Color color = Color.valueOf(teclado.next());
            if (ch == 'r') {
                System.out.print("Altura: ");
                double altura = teclado.nextDouble();
                System.out.print("Largura: ");
                double largura = teclado.nextDouble();
                list.add(new Retangulo(color, altura, largura));
            } else {
                System.out.print("Raio: ");
                double raio = teclado.nextDouble();
                list.add(new Circulo(color, raio));
            }
        }

        System.out.println();
        System.out.println("Shape areas: ");
        for (Shape shape : list) {
            System.out.println(String.format("%.2f", shape.area()));
        }
        teclado.close();
    }
}
