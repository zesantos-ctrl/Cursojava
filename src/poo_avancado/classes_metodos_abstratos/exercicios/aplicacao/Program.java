package poo_avancado.classes_metodos_abstratos.exercicios.aplicacao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import poo_avancado.classes_metodos_abstratos.exercicios.entidades.Companhia;
import poo_avancado.classes_metodos_abstratos.exercicios.entidades.Contribuinte;
import poo_avancado.classes_metodos_abstratos.exercicios.entidades.Individual;

public class Program {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        List<Contribuinte> list = new ArrayList<>();

        System.out.print("Insira o número de pagadores de impostos: ");
        int n = teclado.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Pagador de imposto #" + (i + 1) + ":");
            System.out.print("Individual ou companhia (i/c)?");
            char ch = teclado.next().charAt(0);
            teclado.nextLine();
            System.out.print("Nome: ");
            String nome = teclado.nextLine();
            System.out.println("Renda anual: ");
            double rendaAnual = teclado.nextDouble();
            if (ch == 'i') {
                System.out.println("Gastos com saude: ");
                double gastosSaude = teclado.nextDouble();
                list.add(new Individual(nome, rendaAnual, gastosSaude));
            } else {
                System.out.println("Numero de funcionarios: ");
                int func = teclado.nextInt();
                list.add(new Companhia(nome, rendaAnual, func));
            }
        }

        System.out.println();
        System.out.println("Taxa paga: ");
        double total = 0.0;
        for (Contribuinte c : list) {
            double imposto = c.calcularImposto();
            total += imposto;
            System.out.println(String.format("%.2f%n", args));
        }

        System.out.println();
        System.out.println(String.format("Total arrecadado: %.2f%n", total));

        teclado.close();
    }
}
