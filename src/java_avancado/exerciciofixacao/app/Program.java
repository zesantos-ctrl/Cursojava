package java_avancado.exerciciofixacao.app;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Insira o numero de produtos: ");
        int n = teclado.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Produto #" + (i + 1) + ":");
            System.out.println("Comum, usado ou importado (c/u/i)? ");
            char ch = teclado.next().charAt(0);
        }

        teclado.close();
    }
}
