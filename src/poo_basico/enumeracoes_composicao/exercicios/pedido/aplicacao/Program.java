package poo_basico.enumeracoes_composicao.exercicios.pedido.aplicacao;

import java.text.SimpleDateFormat;
import java.util.Scanner;

import poo_basico.enumeracoes_composicao.exercicios.pedido.entidades.Client;
import poo_basico.enumeracoes_composicao.exercicios.pedido.entidades.OrderItem;
import poo_basico.enumeracoes_composicao.exercicios.pedido.entidades.Order;
import poo_basico.enumeracoes_composicao.exercicios.pedido.entidades.Product;
import poo_basico.enumeracoes_composicao.exercicios.pedido.entidades.enums.OrderStatus;

import java.text.ParseException;
import java.util.Date;

public class Program {
    public static void main(String[] args) throws ParseException {

        Scanner teclado = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("Insira os dados do cliente: ");
        System.out.print("Nome: ");
        String name = teclado.nextLine();
        System.out.print("Email: ");
        String email = teclado.nextLine();
        System.out.print("Data de nascimento (DD/MM/YYYY): ");
        Date birthDate = sdf.parse(teclado.nextLine());

        Client client = new Client(birthDate, email, name);

        System.out.println("Insira os dados do pedido: ");
        System.out.print("Status: ");
        OrderStatus status = OrderStatus.valueOf(teclado.next());

        Order order = new Order(new Date(), status, client);

        System.out.print("Quantos itens para este pedido? ");
        int n = teclado.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println("Insira os dados do item #" + i + ":");
            System.out.print("Nome do produto: ");
            teclado.nextLine();
            String productName = teclado.nextLine();
            System.out.print("preço do produto: ");
            double productPrice = teclado.nextDouble();
            System.out.print("Quantidade: ");
            int quantity = teclado.nextInt();

            Product product = new Product(productName, productPrice);
            OrderItem orderItem = new OrderItem(quantity, productPrice, product);
            order.addItem(orderItem);
        }

        System.out.println();
        System.out.println(order);

    }
}
