package Neps;

import java.util.Scanner;

public class parImpar {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int b, c;
        b = teclado.nextInt();
        c = teclado.nextInt();
        int soma = b + c;

        if (soma % 2 == 1) {
            System.out.println("Cino");
        } else {
            System.out.println("Bino");
        }
    }
}
