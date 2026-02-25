package com.jordan.tycoon;

import java.util.Random;
import java.util.Arrays;

public class Inventario {

    public static final int MAX_DIAS = 30;

    public static String[] productos = {"Cafe", "Galleta", "Refresco", "Sandwich", "TeHelado"};
    public static double[] precios = {1200, 800, 1500, 2500, 1300};
    public static double[] costos = {600, 400, 900, 1500, 700};
    public static int[] stock = {20, 30, 25, 15, 20};

    public static int[] vendidosTotales = new int[productos.length];
    public static int[] vendidosDia = new int[productos.length];
    public static int[][] ventasPorDia = new int[MAX_DIAS][productos.length];

    public static double ingresosTotales = 0;
    public static int puntosCliente = 0;
    public static int diaActual = 0;

    private static final Random random = new Random();

    public static void verCatalogo() {
        System.out.println("\n--- CATÁLOGO ---");
        for (int i = 0; i < productos.length; i++) {
            System.out.println(i + " - " + productos[i] +
                    " | ₡" + precios[i] +
                    " | Stock: " + stock[i]);
        }
    }

    public static void comprar() {
        verCatalogo();
        System.out.print("Producto: ");
        int p = Utilidades.leerEntero();

        if (p < 0 || p >= productos.length) {
            System.out.println("Producto inválido.");
            return;
        }

        System.out.print("Cantidad: ");
        int cantidad = Utilidades.leerEntero();

        if (cantidad <= 0 || stock[p] < cantidad) {
            System.out.println("Cantidad inválida o stock insuficiente.");
            return;
        }

        double total = Promociones.aplicar(p, cantidad);

        stock[p] -= cantidad;
        vendidosTotales[p] += cantidad;
        vendidosDia[p] += cantidad;
        ventasPorDia[diaActual][p] += cantidad;
        ingresosTotales += total;
        puntosCliente += (int)(total / 1000);

        System.out.println("Compra realizada. Total: ₡" + total);
        System.out.println("Puntos acumulados: " + puntosCliente);
    }

    public static void reabastecer() {
        verCatalogo();
        System.out.print("Producto: ");
        int p = Utilidades.leerEntero();
        System.out.print("Cantidad: ");
        int c = Utilidades.leerEntero();

        if (p >= 0 && p < productos.length && c > 0) {
            stock[p] += c;
            System.out.println("Stock actualizado.");
        } else {
            System.out.println("Datos inválidos.");
        }
    }

    public static void eventoAleatorio() {
        int e = random.nextInt(3);
        switch (e) {
            case 0:
                int p1 = random.nextInt(productos.length);
                stock[p1] += 5;
                System.out.println("Evento: Alta demanda en " + productos[p1]);
                break;
            case 1:
                int p2 = random.nextInt(productos.length);
                stock[p2] = Math.max(0, stock[p2] - 4);
                System.out.println("Evento: Producto dañado: " + productos[p2]);
                break;
            default:
                System.out.println("Día estable.");
        }
    }

    public static void resetDia() {
        Arrays.fill(vendidosDia, 0);
        diaActual++;
    }
}
