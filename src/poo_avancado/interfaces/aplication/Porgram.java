package poo_avancado.interfaces.aplication;

import java.security.Provider.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import poo_avancado.interfaces.model.entities.CarRental;
import poo_avancado.interfaces.model.entities.Vehicle;
import poo_avancado.interfaces.model.service.BrazilTaxService;
import poo_avancado.interfaces.model.service.RentalService;

public class Porgram {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Entre com os dados do aluguel");
        System.out.print("Modelo do carro: ");
        String model = teclado.nextLine();
        System.out.print("Retirada (dd/MM/yyyy hh:mm): ");
        LocalDateTime start = LocalDateTime.parse(teclado.nextLine(), fmt);
        System.out.print("Retirada (dd/MM/yyyy hh:mm): ");
        LocalDateTime finish = LocalDateTime.parse(teclado.nextLine(), fmt);

        CarRental cr = new CarRental(start, finish, new Vehicle(model));

        System.out.print("Preço por hora: ");
        double priceHour = teclado.nextDouble();
        System.out.print("Preço por dia: ");
        double priceDay = teclado.nextDouble();

        Service rentalService = new RentalService(pricePerDay, pricePerHour, new BrazilTaxService());

        rentalService.processInvoice(cr);

        System.out.println("Fatura: ");
        System.out.print("Pagamento basico: " + String.format("%.2f", cr.getInvoice().getBasicPayment()));
        System.out.print("Imposto: " + String.format("%.2f", cr.getInvoice().getTax()));
        System.out.print("Pagemento total: " + String.format("%.2f", cr.getInvoice().getTotalPayment()));
        teclado.close();
    }
}
