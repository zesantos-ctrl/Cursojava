package poo_avancado.heranca_polimorfismo.exercicios.fixacao.aplicacao;

import poo_avancado.heranca_polimorfismo.exercicios.fixacao.entidades.Product;
import poo_avancado.heranca_polimorfismo.exercicios.fixacao.entidades.UsedProduct;
import poo_avancado.heranca_polimorfismo.exercicios.fixacao.entidades.ImportedProduct;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        List<Product> list = new ArrayList<>();

        System.out.print("Insira o numero de produtos: ");
        int n = teclado.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Produto #" + (i + 1) + ":");
            System.out.print("Comum, usado ou importado (c/u/i)? ");
            char ch = teclado.next().charAt(0);
            System.out.print("Nome: ");
            teclado.nextLine();
            String nome = teclado.nextLine();
            System.out.print("Preço: ");
            double preco = teclado.nextDouble();
            if (ch == 'c') {
                list.add(new Product(nome, preco));
            } else if (ch == 'u') {
                System.out.print("Data de fabricação (DD/MM/YYYY): ");
                LocalDate date = LocalDate.parse(teclado.next(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                list.add(new UsedProduct(nome, preco, date));
            } else {
                System.out.print("Taxa de importação: ");
                double customFee = teclado.nextDouble();
                list.add(new ImportedProduct(nome, preco, customFee));
            }
        }

        System.out.println();
        System.out.println("Price tags: ");
        for (Product prod : list) {
            System.out.println(prod.priceTag());
        }
        teclado.close();
    }
}
