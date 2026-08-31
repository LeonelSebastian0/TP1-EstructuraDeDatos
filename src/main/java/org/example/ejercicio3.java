package org.example;

import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Ingrese la cantidad de productos (n): ");
        int n = scanner.nextInt();


        int[] cantidades = new int[n];
        double[] costos = new double[n];


        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Producto " + (i + 1) + " ---");
            System.out.print("Cantidad: ");
            cantidades[i] = scanner.nextInt();
            System.out.print("Costo unitario ($): ");
            costos[i] = scanner.nextDouble();
        }

        double precioTotal = 0.0;


        System.out.println("\n========================================");
        System.out.println("PRODUCTOS QUE SUPERAN LOS $1000 EN TOTAL");
        System.out.println("========================================");

        for (int i = 0; i < n; i++) {
            double subtotalProducto = cantidades[i] * costos[i];
            precioTotal += subtotalProducto;


            if (subtotalProducto > 1000) {
                System.out.println("Producto " + (i + 1) + ": Cantidad = " + cantidades[i]
                        + " | Costo U. = $" + costos[i]
                        + " | Subtotal = $" + subtotalProducto);
            }
        }


        System.out.println("----------------------------------------");
        System.out.println("Precio total de todos los productos: $" + precioTotal);

        scanner.close();
    }
}