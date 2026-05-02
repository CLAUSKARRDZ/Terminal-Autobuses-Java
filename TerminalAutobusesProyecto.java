package com.mycompany.terminalautobusesproyecto;

import java.util.Scanner;

/**
 * Programa para la gestión de ventas de boletos en una terminal de autobuses.
 * Implementa estructuras cíclicas, selectivas y métodos con/sin retorno.
 */
public class TerminalAutobusesProyecto { // <--- AQUÍ ESTÁ EL CAMBIO

    // ii. Declaración de constantes (Precios fijos por destino)
    private static final double PRECIO_VILLAHERMOSA = 120.0;
    private static final double PRECIO_CARDENAS = 180.0;
    private static final double PRECIO_COMALCALCO = 250.0;
    private static final double DESCUENTO_PORCENTAJE = 0.10;

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        int cantidadPasajeros;
        String continuar;

        System.out.println("---- Bienvenidos al sistema de terminal de autobuses ----");
        
        do {
            System.out.print("Por favor ingrese la cantidad de pasajeros a registrar: ");
            while (!leer.hasNextInt()) {
                System.out.println("Error: Ingrese un número entero válido.");
                leer.next();
            }
            cantidadPasajeros = leer.nextInt();

            for (int i = 1; i <= cantidadPasajeros; i++) {
                System.out.println("\nPasajero " + i);
                procesarVenta(leer);
            }

            System.out.print("\n¿Desea realizar otro registro completo? (si/no): ");
            continuar = leer.next();
            
        } while (continuar.equalsIgnoreCase("si"));

        System.out.println("Programa finalizado.");
        leer.close();
    }

    public static void procesarVenta(Scanner sc) {
        sc.nextLine(); 
        System.out.print("Nombre del pasajero: ");
        String nombre = sc.nextLine();

        System.out.println("Por favor seleccione un destino:");
        System.out.println("1. Villahermosa - $120\n2. Cárdenas - $180\n3. Comalcalco - $250");
        System.out.print("Por favor ingresa el número de destino: ");
        int opcionDestino = sc.nextInt();

        System.out.print("Escriba la cantidad de boletos: ");
        int cantidadBoletos = sc.nextInt();

        System.out.print("¿Desea aplicar descuento? (si/no): ");
        String aplicarDesc = sc.next();

        double precioUnitario = 0;
        
        switch (opcionDestino) {
            case 1: precioUnitario = PRECIO_VILLAHERMOSA; break;
            case 2: precioUnitario = PRECIO_CARDENAS; break;
            case 3: precioUnitario = PRECIO_COMALCALCO; break;
            default: System.out.println("Destino no válido."); break;
        }

        double subtotal = precioUnitario * cantidadBoletos;
        double totalFinal = subtotal;

        if (aplicarDesc.equalsIgnoreCase("si")) {
            double ahorro = calcularDescuento(subtotal);
            totalFinal = subtotal - ahorro;
        }

        System.out.println("\nResumen de compra:");
        System.out.println("Pasajero: " + nombre);
        System.out.println("Precio por boleto: $" + precioUnitario);
        System.out.println("Cantidad de boletos: " + cantidadBoletos);
        
        if (aplicarDesc.equalsIgnoreCase("si")) {
            System.out.println("Se aplicó descuento del 10%");
        } else {
            System.out.println("No se aplicó descuento");
        }
        System.out.println("Total a pagar: $" + totalFinal);
    }

    public static double calcularDescuento(double monto) {
        return monto * DESCUENTO_PORCENTAJE;
    }
}