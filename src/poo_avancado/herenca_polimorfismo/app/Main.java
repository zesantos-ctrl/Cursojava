package herenca_polimorfismo.app;

import java.util.ArrayList;
import java.util.List;
import poo_avancado.herenca_polimorfismo.entities.Account;
import poo_avancado.herenca_polimorfismo.entities.BusinessAccount;
import poo_avancado.herenca_polimorfismo.entities.SavingAccount;

public class Main {
    public static void main(String[] args) {

        List<Account> list = new ArrayList();

        list.add(new SavingAccount(1001, "Alex", 0.0, 0.01));
        list.add(new SavingAccount(1002, "Maria", 0.0, 0.01));
        list.add(new BusinessAccount(1003, "Bob", 0.0, 500.0));
        list.add(new BusinessAccount(1004, "John", 0.0, 1000.0));

        double sum = 0.0;
        for (Account acc : list) {
            sum += acc.getBalance();
        }
        System.out.printf("Total balance: %.2f%n", sum);
        for (Account acc : list) {
            acc.deposit(10.0);
        }
        for (Account acc : list) {
            System.out.println("Updated balance for " + acc.getHolder() + ": " + String.format("%.2f", acc.getBalance()));
        }
    }
}
