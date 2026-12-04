package poo_basico.vetores_listas_matrizes.matrizes.aplicacao;

import java.util.Scanner;

public class InteiroMatriz {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("linhas: ");
        int m = teclado.nextInt();
        System.out.println("Colunas");
        int n = teclado.nextInt();

        int[][] mat = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = teclado.nextInt();
            }
        }
        System.out.print("X: ");
        int x = teclado.nextInt();

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] == x) {
                    System.out.println("Position " + i + "," + j + ":");
                    if (j - 1 >= 0) {
                        System.out.println("Left: " + mat[i][j - 1]);
                    }
                    if (j + 1 < mat[0].length) {
                        System.out.println("Right: " + mat[i][j + 1]);
                    }
                    if (i + 1 < mat.length) {
                        System.out.println("down: " + mat[i + 1][j]);
                    }
                    if (i - 1 >= 0) {
                        System.out.println("up: " + mat[i - 1][j]);
                    }
                }
            }
        }

        teclado.close();
    }
}
