package Neps;

import java.util.Scanner;

public class Fliper {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int p, r = 0;

        p = teclado.nextInt();
        r = teclado.nextInt();

        if (p == 0) {
            System.out.println("C");
        } else {
            if (r == 0) {
                System.out.println("B");
            } else {
                System.out.println("A");
            }
        }
    }
}
