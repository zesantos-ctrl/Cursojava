package poo_avancado.generics_set_map.aplicacao;

import poo_avancado.generics_set_map.services.PrintService;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        PrintService ps = new PrintService();

        System.out.print("How many values? ");
        int n = teclado.nextInt();

        for (int i = 0; i < n; i++) {
            Integer value = teclado.nextInt();
            ps.addValue(value);
        }

        ps.print();
        Integer x = ps.first();
        System.out.println("First: " + ps.first());

        teclado.close();

    }
}
