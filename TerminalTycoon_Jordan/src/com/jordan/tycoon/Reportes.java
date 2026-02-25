package com.jordan.tycoon;

public class Reportes {

    public static void cierreDeDia() {

        System.out.println("\n--- CIERRE DÍA " + Inventario.diaActual + " ---");

        double ganancias = 0;

        for (int i = 0; i < Inventario.productos.length; i++) {
            ganancias += Inventario.vendidosDia[i] *
                    (Inventario.precios[i] - Inventario.costos[i]);
        }

        System.out.println("Ingresos acumulados: ₡" + Inventario.ingresosTotales);
        System.out.println("Ganancias del día: ₡" + ganancias);

        ranking();
        Inventario.eventoAleatorio();
        Inventario.resetDia();
    }

    public static void ranking() {
        int max = 0;
        for (int i = 1; i < Inventario.productos.length; i++) {
            if (Inventario.vendidosTotales[i] > Inventario.vendidosTotales[max]) {
                max = i;
            }
        }
        System.out.println("Producto más vendido total: " + Inventario.productos[max]);
    }

    public static void simularDias() {
        System.out.print("¿Cuántos días?: ");
        int d = Utilidades.leerEntero();

        for (int i = 0; i < d && Inventario.diaActual < Inventario.MAX_DIAS; i++) {
            cierreDeDia();
        }
    }

    public static void verHistorico() {
        System.out.println("\n--- HISTÓRICO ---");
        for (int d = 0; d < Inventario.diaActual; d++) {
            System.out.print("Día " + d + ": ");
            for (int p = 0; p < Inventario.productos.length; p++) {
                System.out.print(Inventario.productos[p] + "=" +
                        Inventario.ventasPorDia[d][p] + " ");
            }
            System.out.println();
        }
    }
}
