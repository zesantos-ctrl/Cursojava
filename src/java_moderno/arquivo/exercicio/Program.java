package java_moderno.arquivo.exercicio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import java_moderno.arquivo.exercicio.enitities.Produto;

public class Program {
    public static void main(String[] args) throws ParseException {

        Scanner teclado = new Scanner(System.in);

        List<Produto> list = new ArrayList<>();

        System.out.println("Enter file path: ");
        String source = teclado.nextLine();

        File sourceFile = new File(source);
        String sourceFolder = sourceFile.getParent();

        boolean success = new File(sourceFolder + "\\out").mkdir();

        String target = sourceFolder + "\\out\\summary.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(source))) {
            String itemCsv = br.readLine();
            while (itemCsv != null) {

                String[] fields = itemCsv.split(",");
                String nome = fields[0];
                double preco = Double.parseDouble(fields[1]);
                int qtd = Integer.parseInt(fields[2]);

                list.add(new Produto(nome, preco, qtd));

                itemCsv = br.readLine();
            }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(target))) {
                for (Produto item : list) {
                    bw.write(item.getNome() + ", " + String.format("%.2f", item.total()));
                    bw.newLine();
                }
                
            } catch (IOException e) {
                System.out.println("Error writing file: " + e.getMessage());
            }
        } catch (IOException e) {
            System.out.println("Error write file: " + e.getMessage());
        }
    }
}
