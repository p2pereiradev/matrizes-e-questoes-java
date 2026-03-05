package questoes;

import java.util.Scanner;

public class questaoTres{
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[][] numeros = new int[5][5];


        for(int i = 0; i < numeros.length; i++){
            for(int j = 0; j < numeros[i].length; j++){
                numeros[i][j] = teclado.nextInt();
        }

        }
        for(int i = 0; i < numeros.length; i++){
            for(int j = 0; j < numeros[i].length; j++){
                numeros[i][j] = numeros[i][j] * numeros[i][j] * numeros[i][j];
                System.out.print(" " + numeros[i][j]);
            }
            System.out.println(" ");
        }
        System.out.println(numeros[2][2]);
    }
}