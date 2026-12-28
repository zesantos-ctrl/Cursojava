package poo_avancado.interfaces.exercicio.application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import poo_avancado.interfaces.exercicio.model.entities.Contrato;
import poo_avancado.interfaces.exercicio.model.entities.Parcela;
import poo_avancado.interfaces.exercicio.model.service.ContratoService;
import poo_avancado.interfaces.exercicio.model.service.Paypal;

public class Program {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Entre com os dados do contrato:");
        System.out.print("Numero: ");
        int numeroContrato = teclado.nextInt();
        teclado.nextLine();
        System.out.print("Data (dd/MM/yyyy): ");
        LocalDate dataContrato = LocalDate.parse(teclado.nextLine(), fmt);
        System.out.print("Valor total do contrato: ");
        double total = teclado.nextDouble();
        System.out.print("Número de meses para parcelamento: ");
        int meses = teclado.nextInt();

        Contrato contrato = new Contrato(dataContrato, numeroContrato, total);
        ContratoService service = new ContratoService(new Paypal());

        service.processoContrato(contrato, meses);
        List<Parcela> parcelas = contrato.getParcelas();

        System.out.println("Parcelas:");
        for (Parcela p : parcelas) {
            System.out.println(p.getDataVencimento().format(fmt) + " - " + String.format("%.2f", p.getValor()));
        }
    }
}
