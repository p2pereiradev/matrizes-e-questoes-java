package questoes;

import java.util.Scanner;

public class questaoCinco {
    public static void main(String[] args) {

        int[][] numeros = new int[7][8];

        int soma = 0;

        for(int i = 0; i < numeros.length; i++){
            for(int j = 0; j < numeros[i].length; j++){
                numeros[i][j] = i + j;
                soma += numeros[i][j];
            }
        }
        for(int i = 0; i < numeros.length; i++){
            for(int j = 0; j < numeros[i].length; j++){
                System.out.print(" " + numeros[i][j]);
            }
            System.out.println(" ");
        }
        System.out.println("Matriz [0][0]: " + numeros [0][0]);
        System.out.println("Matriz [6][7]: " + numeros [6][7]);
    }
}
