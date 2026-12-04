package poo_basico.enumeracoes_composicao.exercicios.aplicacao;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import poo_basico.enumeracoes_composicao.exercicios.entidades.Departamento;
import poo_basico.enumeracoes_composicao.exercicios.entidades.HourContract;
import poo_basico.enumeracoes_composicao.exercicios.entidades.Worker;
import poo_basico.enumeracoes_composicao.exercicios.entidades.enums.WorkerLevel;

public class Program {
    public static void main(String[] args) throws ParseException {

        Scanner teclado = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");


        System.out.println("Entre com o nome do departamento: ");
        String departamentoNome = teclado.nextLine();
        System.out.println("Insira os dados do trabalhador ");
        System.out.println("Nome: ");
        String nome = teclado.nextLine();
        System.out.println("Level: ");
        String level = teclado.nextLine();
        System.out.println("Salario base: ");
        Double salario = teclado.nextDouble();
        Worker worker = new Worker(nome, WorkerLevel.valueOf(level), salario, new Departamento(departamentoNome));

        System.out.println("Quantos contratos esse trabalhador vai ter?");
        int n = teclado.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Insira os dado do contrato: " + i + " data:");
            System.out.println("Date (DD/MM/YYYY): ");
            Date contractDate = sdf.parse(teclado.next());
            System.out.println("Valor por hora: ");
            int valuePerHour = teclado.nextInt();
            System.out.println("Duratuion(HOURS): ");
            int hour = teclado.nextInt();
            HourContract contract = new HourContract(contractDate, valuePerHour, (double) hour);
            worker.addContract(contract);
        }

        System.out.println();
        System.out.println("ENter month and year to calculate income (MM/yyyy): ");
        String monthAndYear = teclado.next();
        int month = Integer.parseInt(monthAndYear.substring(0, 2));
        int year = Integer.parseInt(monthAndYear.substring(3));
        System.out.println("Nome: " + worker.getNome());
        System.out.println("Departamneto: " + worker.getDepartamento().getNome());
        System.out.println("Income for " + monthAndYear + ": " + String.format("%.2f", worker.income(year, month)));
    }
}
