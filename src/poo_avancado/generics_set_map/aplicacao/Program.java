package poo_avancado.generics_set_map.aplicacao;

import poo_avancado.generics_set_map.services.PrintService;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        PrintService<String> ps = new PrintService<>();

        System.out.print("How many values? ");
        int n = teclado.nextInt();

        for (int i = 0; i < n; i++) {
            String value = teclado.next();
            ps.addValue(value);
        }

        ps.print();
        String x = ps.first();
        System.out.println("First: " + ps.first());

        teclado.close();

    }
}
