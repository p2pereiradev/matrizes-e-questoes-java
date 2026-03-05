package questoes;

import java.util.Scanner;

public class questaoUm{
    public static void main(String[] args){
        int[][] numeros = new int[4][3];
        
        Scanner teclado = new Scanner(System.in);

        int valor = 11;

        for(int i = 0; i < numeros.length; i++){
            for(int j = 0; j < numeros[i].length; j++){
                numeros[i][j] = teclado.nextInt();
                valor += numeros[i][j];
                valor++;
            }
        }
        for(int i = 0; i < numeros.length; i++){
            for(int j = 0; j < numeros[i].length; j++){
                System.out.print(" " + numeros[i][j]);
            }
            System.out.println(" ");
        }
        teclado.close();
    }
}