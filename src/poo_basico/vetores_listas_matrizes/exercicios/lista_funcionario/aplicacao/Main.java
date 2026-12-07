package poo_basico.vetores_listas_matrizes.exercicios.lista_funcionario.aplicacao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import poo_basico.vetores_listas_matrizes.exercicios.lista_funcionario.entidades.Funcionario;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        List<Funcionario> f = new ArrayList<>();

        System.out.print("Quantos funcionarios serão registrados? ");
        int n = teclado.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println();
            System.out.println("Funcionario #" + (i + 1) + ":");
            System.out.print("Id: ");
            int id = teclado.nextInt();
            System.out.print("Nome: ");
            teclado.nextLine();
            String nome = teclado.nextLine();
            System.out.print("Salario: ");
            double salario = teclado.nextDouble();
            Funcionario func = new Funcionario(id, nome, salario);
            f.add(func);
        }

        System.out.println("Enter the employee id that  will have salary inrease: ");
        int idBusca = teclado.nextInt();
        Funcionario idResult = f.stream()
                .filter(x -> x.getId() == idBusca)
                .findFirst().orElse(null);

        if (idResult == null) {
            System.out.println("Este ID não existe.");
        } else {
            System.out.println("Enter the percentage: ");
            double prc = teclado.nextDouble();
            idResult.aumento(prc);
        }

        System.out.println();
        System.out.println("Lista de funcionarios: ");
        for (Funcionario t : f) {
            System.out.println(t);
        }

        teclado.close();
    }
}
