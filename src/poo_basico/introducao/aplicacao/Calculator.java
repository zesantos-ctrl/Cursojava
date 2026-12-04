package poo_basico.introducao.aplicacao;

public class Calculator {

    // Constante, uma vez atribuido não muda.
    public static final double PI = 3.14159;

    public static double circumFerence(double radius) {
        return 2.0 * PI * radius;
    }

    public static double volume(double radius) {
        return 4.0 * PI * radius * radius * radius / 3.0;
    }
}
