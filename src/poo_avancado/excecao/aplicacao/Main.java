package poo_avancado.excecao.aplicacao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        metodo1();

        System.out.println("Fim do pograma");

    }

    public static void metodo1(){
        System.out.println("Metodo 1");
        metodo2();
        System.out.println("Metodo 1acabou");
    }

    public static void metodo2() {
        System.out.println("Metodo 2");
        Scanner teclado = new Scanner(System.in);
        try {
            String[] vect = teclado.nextLine().split(" ");
            int position = teclado.nextInt();
            System.out.println(vect[position]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Posição inválida!");
            e.printStackTrace();
            teclado.next();
        } catch (InputMismatchException e) {
            System.out.println("Input error");
        }
        teclado.close();
         System.out.println("Metodo 2 acabou");
    }
}
