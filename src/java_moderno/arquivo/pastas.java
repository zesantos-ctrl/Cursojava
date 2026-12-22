package java_moderno.arquivo;

import java.io.File;
import java.util.Scanner;

public class pastas {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Enter a folder path: ");
        String strPath = teclado.nextLine();

        File path = new File(strPath);
        // Função lambda
        File[] folders = path.listFiles(File::isDirectory);
        System.out.println("Folders: ");
        for (File folder : folders) {
            System.out.println(folder);
        }

        File[] files = path.listFiles(File::isFile);
        System.out.println("Files: ");
        for (File file : files) {
            System.out.println(file);
        }

        //Criando uma pasta
        boolean success = new File(strPath + "\\subdir").mkdir();
        System.out.println("Criado com sucesso " + success);
        teclado.close();
    }
}
