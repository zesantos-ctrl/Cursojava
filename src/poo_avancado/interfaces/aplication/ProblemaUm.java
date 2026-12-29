package poo_avancado.interfaces.aplication;

import poo_avancado.interfaces.model.entities.Funcionario;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProblemaUm {
    public static void main(String[] args) {

        List<Funcionario> list = new ArrayList<>();
        String path = "C:\\temp\\in.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String funcionarioCvs = br.readLine();
            while (funcionarioCvs != null) {
                String[] fields = funcionarioCvs.split(",");
                list.add(new Funcionario(fields[0],Double.parseDouble(fields[1])));
                funcionarioCvs = br.readLine();
            }
            Collections.sort(list);
            for (Funcionario f : list) {
                System.out.println(f.getName() + ", " + f.getSalario());
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
