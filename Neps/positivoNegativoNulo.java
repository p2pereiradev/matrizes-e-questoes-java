package Neps;

import java.util.Scanner;

public class positivoNegativoNulo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int x;
        x = teclado.nextInt();

        if (x >= 1) {
            System.out.println("positivo");
        } else if (x <= -1) {
            System.out.println("negativo");
        } else if (x == 0) {
            System.out.println("nulo");
        }
    }
}
