package poo_avancado.interfaces.aplication;


import poo_avancado.interfaces.model.service.BrazilInterestService;
import poo_avancado.interfaces.model.service.InterestService;
import poo_avancado.interfaces.model.service.UsaInterestService;

import java.util.Scanner;

public class Conta {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Amount: ");
        double amount = teclado.nextDouble();
        System.out.print("Months: ");
        int months = teclado.nextInt();

        InterestService is = new BrazilInterestService(2.0);
        double payment = is.payment(amount, months);

        System.out.println("Payment after " + months + " months:");
        System.out.println(String.format("%.2f", payment));
    }
}
