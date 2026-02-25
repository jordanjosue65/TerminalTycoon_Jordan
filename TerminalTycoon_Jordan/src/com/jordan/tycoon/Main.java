package com.jordan.tycoon;

public class Main {

    public static void main(String[] args) {

        int opcion;

        do {
            Menu.mostrar();
            opcion = Utilidades.leerEntero();

            switch (opcion) {
                case 1:
                    Inventario.verCatalogo();
                    break;
                case 2:
                    Inventario.comprar();
                    break;
                case 3:
                    Inventario.reabastecer();
                    break;
                case 4:
                    Reportes.cierreDeDia();
                    break;
                case 5:
                    Reportes.simularDias();
                    break;
                case 6:
                    Reportes.verHistorico();
                    break;
                case 0:
                    System.out.println("Sistema finalizado.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }
}
