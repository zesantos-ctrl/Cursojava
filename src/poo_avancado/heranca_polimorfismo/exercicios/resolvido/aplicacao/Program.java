package poo_avancado.heranca_polimorfismo.exercicios.resolvido.aplicacao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import poo_avancado.heranca_polimorfismo.exercicios.resolvido.entidades.Employee;
import poo_avancado.heranca_polimorfismo.exercicios.resolvido.entidades.OutsourceEmployee;

public class Program {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        List<Employee> list = new ArrayList<>();

        System.out.print("Insira a quantidade de funcionarios: ");
        int n = teclado.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Insira os dados do funcionario #" + (i + 1) + ";");
            System.out.print("Funcionario terceirizado (y/n)? ");
            char ch = teclado.next().charAt(0);
            System.out.print("Nome: ");
            teclado.nextLine();
            String name = teclado.nextLine();
            System.out.print("Horas: ");
            int hours = teclado.nextInt();
            System.out.print("Valor por hora: ");
            double valuePerHours = teclado.nextDouble();
            if (ch == 'y') {
                System.out.print("Adicional: ");
                double additionalCharge = teclado.nextDouble();
                list.add(new OutsourceEmployee(name, hours, valuePerHours, additionalCharge));
            } else {
                list.add(new Employee(name, hours, valuePerHours));
            }
        }

        System.out.println();
        System.out.println("Pagametos: ");
        for (Employee emp : list) {
            System.out.println(emp.getName() + " - $" + String.format("%.2f", emp.payment()));
        }

        teclado.close();
    }
}
