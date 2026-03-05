package Neps;

import java.util.Scanner;

public class areadoQuadrado {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        int l = teclado.nextInt();
        int quad = (l * l);

        System.out.println(quad);
    }
}
