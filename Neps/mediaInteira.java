package Neps;

import java.util.Scanner;

public class mediaInteira {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int a, b;
        a = teclado.nextInt();
        b = teclado.nextInt();

        int calc = (a + b) / 2;
        System.out.println(calc);
    }
}
