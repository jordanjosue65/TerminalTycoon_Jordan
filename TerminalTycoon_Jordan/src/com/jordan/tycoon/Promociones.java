package com.jordan.tycoon;

public class Promociones {

    public static double aplicar(int p, int cantidad) {

        System.out.println("Promoción:");
        System.out.println("1. Ninguna");
        System.out.println("2. 2x1");
        System.out.println("3. Descuento volumen (>5)");
        System.out.println("4. Happy Hour (20%)");

        int promo = Utilidades.leerEntero();
        double total = Inventario.precios[p] * cantidad;

        switch (promo) {
            case 2:
                int pagar = (cantidad / 2) + (cantidad % 2);
                total = pagar * Inventario.precios[p];
                break;
            case 3:
                if (cantidad > 5) total *= 0.9;
                break;
            case 4:
                total *= 0.8;
                break;
        }

        return total;
    }
}
