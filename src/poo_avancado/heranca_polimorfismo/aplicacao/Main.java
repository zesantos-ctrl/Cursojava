package poo_avancado.heranca_polimorfismo.aplicacao;

import java.util.ArrayList;
import java.util.List;
import poo_avancado.heranca_polimorfismo.entidades.Account;
import poo_avancado.heranca_polimorfismo.entidades.BusinessAccount;
import poo_avancado.heranca_polimorfismo.entidades.SavingAccount;

public class Main {
    public static void main(String[] args) {

        List<Account> list = new ArrayList<>();

        list.add(new SavingAccount(1001, "Alex", 500.0, 0.01));
        list.add(new SavingAccount(1002, "Maria", 300.0, 0.01));
        list.add(new BusinessAccount(1003, "Bob", 1000.0, 400.0));
        list.add(new BusinessAccount(1004, "John", 500.0, 500.0));

        double sum = 0.0;
        for (Account acc : list) {
            sum += acc.getBalance();
        }
        System.out.printf("Total balance: %.2f%n", sum);
        for (Account acc : list) {
            acc.deposit(10.0);
        }
        for (Account acc : list) {
            System.out.println("Updated balance for "
                    + acc.getHolder()
                    + ": "
                    + String.format("%.2f", acc.getBalance()));
        }
    }
}
