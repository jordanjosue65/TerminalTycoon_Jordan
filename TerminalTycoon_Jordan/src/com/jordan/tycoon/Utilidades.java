package com.jordan.tycoon;

import java.util.Scanner;

public class Utilidades {

    private static final Scanner sc = new Scanner(System.in);

    public static int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Ingrese número válido: ");
            }
        }
    }
}
