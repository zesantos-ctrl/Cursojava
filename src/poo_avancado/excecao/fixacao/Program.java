package poo_avancado.excecao.fixacao;

import java.util.Scanner;
import poo_avancado.excecao.fixacao.model.entidades.Account;
import poo_avancado.excecao.fixacao.model.nyException.DomainException;

public class Program {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Insira os dados da conta: ");
        System.out.print("Numero: ");
        int number = teclado.nextInt();
        System.out.print("Titular: ");
        teclado.nextLine();
        String holder = teclado.nextLine();
        System.out.print("Saldo inicial: ");
        double initialBalance = teclado.nextDouble();
        System.out.print("Limite de saque: ");
        double withDrawnLimit = teclado.nextDouble();
        Account acc = new Account(number, holder, initialBalance, withDrawnLimit);

        System.out.println();
        System.out.print("Informe uma quantia para sacar: ");
        double amount = teclado.nextDouble();

        try {
            acc.withDraw(amount);
            System.out.printf("Novo saldo: %.2f%n", acc.getBalance());
        } catch (DomainException e) {
            System.out.println(e.getMessage());
        }

        teclado.close();
    }
}
