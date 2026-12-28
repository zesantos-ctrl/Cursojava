package poo_avancado.heranca_polimorfismo.aplicacao;

import poo_avancado.heranca_polimorfismo.entidades.Account;
import poo_avancado.heranca_polimorfismo.entidades.BusinessAccount;
import poo_avancado.heranca_polimorfismo.entidades.SavingAccount;

public class Program {
    public static void main(String[] args) {

        Account acc = new Account(1001, "Alex", 100.0);
        BusinessAccount bacc = new BusinessAccount(1002, "Maria", 0.0, 500.0);

        // UPCASTING
        Account acc1 = bacc;
        Account acc2 = new BusinessAccount(1003, "Bob", 0.0, 1000.0);
        Account acc3 = new SavingAccount(1004, "John", 0.0, 0.01);

        System.out.println("Account 1001 balance: " + acc.getBalance());
        System.out.println("Account 1001 balance: " + acc1.getBalance());
        
        // DOWNCASTING
        BusinessAccount acc4 = (BusinessAccount) acc2;
        acc4.loan(100.0);

        // BusinessAccount acc4 = (BusinessAccount) acc3;
        if (acc3 instanceof BusinessAccount) {
            BusinessAccount acc5 = (BusinessAccount) acc3;
            acc5.loan(200.0);
            System.out.println("Loan!");
        }

        if (acc3 instanceof SavingAccount) {
            SavingAccount acc5 = (SavingAccount) acc3;
            acc5.updateBalance();
            System.out.println("Update!");
        }

        Account acc6 = new Account(1005, "Alex", 1000.0);
        acc6.withDraw(200.0);
        System.out.println("Account 1005 balance: " + acc6.getBalance());

        Account acc7 = new SavingAccount(1006, "Maria", 1000.0, 0.01);
        acc7.withDraw(200.0);
        System.out.println("Account 1006 balance: " + acc7.getBalance());

        Account acc8 = new BusinessAccount(1007, "Bob", 1000.0, 500.0);
        acc8.withDraw(200.0);
        System.out.println("Account 1007 balance: " + acc8.getBalance());

        Account x = new Account(1020, "JHON", 1000.0);
        Account y = new SavingAccount(1023, "jane", 1000.0, 0.01);

        x.withDraw(50.0);
        y.withDraw(50.0);

        System.out.println(x.getBalance());
        System.out.println(y.getBalance());
    }
}
