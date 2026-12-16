package poo_avancado.excecao.fixacao;

import java.util.Scanner;
import poo_avancado.excecao.fixacao.model.nyException.DomainException;

public class Program {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        try {
            System.out.println("Insira os dados da conta: ");
            System.out.print("Numero: ");
            int number = teclado.nextInt();

            System.out.print("Titular: ");
            String holder = teclado.nextLine();
        } catch (DomainException e) {
            System.out.println("");
        } catch 

    }
}
