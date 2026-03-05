package questoes;

import java.util.Scanner;

public class questaoQuatro{
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("ordem da matriz: ");
        int n = teclado.nextInt();

        int[][] numeros = new int[n][n];  

        int soma = 0;



        for(int i = 0; i < numeros.length; i++){
            for(int j = 0; j < numeros[i].length; j++){
                numeros[i][j] = teclado.nextInt();
                if (i == j) {
                    soma = numeros[i][j] + soma;
                }
            }
        }
        for(int i = 0; i < numeros.length; i++){
            for(int j = 0; j < numeros[i].length; j++){
                System.out.print(numeros[i][j] + " ");
            }
            System.out.println(" ");
        }
        System.out.println("soma das matrizes: " + soma);
    }
}