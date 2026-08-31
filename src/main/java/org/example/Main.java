package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner datos = new Scanner(System.in);

        System.out.println("¿Cuántas notas desea ingresar?");
        int n = datos.nextInt();

        int[] notas = new int[n];
        int suma = 0;
        int notaMaxima = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese la nota N° " + (i + 1));
            notas[i] = datos.nextInt();

            suma += notas[i];

            if (notas[i] > notaMaxima) {
                notaMaxima = notas[i];
            }
        }

        double promedio = (double) suma / n;

        System.out.println("La nota más alta es: " + notaMaxima);
        System.out.println("El promedio de notas es: " + promedio);
    }
}