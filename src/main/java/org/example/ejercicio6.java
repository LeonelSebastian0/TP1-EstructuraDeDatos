package org.example;

import java.util.Scanner;

public class ejercicio6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int mejorVehiculo = 0;
        double menorTiempo = Double.MAX_VALUE;

        System.out.println("=== REGISTRO DE TIEMPOS DE LA CARRERA ===");


        for (int i = 1; i <= 12; i++) {
            System.out.println("\nCompetidor " + i + ":");

            System.out.print("Ingrese el número de vehículo: ");
            int numeroVehiculo = scanner.nextInt();

            System.out.print("Ingrese el tiempo en segundos: ");
            double tiempo = scanner.nextDouble();


            if (tiempo < menorTiempo) {
                menorTiempo = tiempo;
                mejorVehiculo = numeroVehiculo;
            }
        }


        System.out.println("\n----------------------------------------");
        System.out.println("          RESULTADO DEL GANADOR         ");
        System.out.println("----------------------------------------");
        System.out.println("Número de vehículo: " + mejorVehiculo);
        System.out.println("Menor tiempo realizado: " + menorTiempo + " segundos");

        scanner.close();
    }
}