package poo_avancado.excecao.exercicios;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import poo_avancado.excecao.exercicios.model.entities.Reservation;

public class Program {
    public static void main(String[] args) throws ParseException {

        Scanner teclado = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.print("Numero do quarto: ");
        int number = teclado.nextInt();
        System.out.println("Check-in date (dd/MM/yyyy): ");
        Date checkIn = sdf.parse(teclado.next());
        System.out.println("Check-out date");
        Date checkOut = sdf.parse(teclado.next());

        if (!checkOut.after(checkIn)) {
            System.out.println("Error inn reservation: check-out date must be after ");
        }
        else {
            Reservation reservation = new Reservation(number, checkIn, checkOut);
            System.out.println("Reservation: " +reservation);


        
        System.out.println();
        System.out.println("Enter to update the reservation: ");
        System.out.print("Check-in date (dd/MM/yyyy): ");
        checkIn = sdf.parse(teclado.next());
        System.out.print("Check-out date (dd/MM/yyyy): ");
        checkOut = sdf.parse(teclado.next());

        String error = Reservation.updateDates(checkIn, checkOut);
        if (error != null) {
            System.out.println("Error in reservation: " + error);
        } else {
            System.out.println("Reservation: " + Reservation);
        }
    }
    }
}
