package com.jordan.tycoon;

public class Menu {

    public static void mostrar() {
        System.out.println("\n====== TERMINAL TYCOON PRO ======");
        System.out.println("Día actual: " + Inventario.diaActual);
        System.out.println("1. Ver catálogo");
        System.out.println("2. Comprar");
        System.out.println("3. Reabastecer (Admin)");
        System.out.println("4. Cierre de día");
        System.out.println("5. Simular N días");
        System.out.println("6. Ver histórico de ventas");
        System.out.println("0. Salir");
        System.out.print("Seleccione opción: ");
    }
}
