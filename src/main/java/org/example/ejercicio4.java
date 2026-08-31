package org.example;

import java.util.Scanner;

public class ejercicio4 {
    public static void main(String[] args) {
        Scanner datos = new Scanner(System.in);
        final int CANTIDAD_CAMIONES = 30;

        String[] patentes = new String[CANTIDAD_CAMIONES];
        String[] choferes = new String[CANTIDAD_CAMIONES];
        String[] tiposCarga = new String[CANTIDAD_CAMIONES];
        String[] horasEgreso = new String[CANTIDAD_CAMIONES];

        int camionesConTe = 0;

        for (int i = 0; i < CANTIDAD_CAMIONES; i++) {
            System.out.println("=== Camión N° " + (i + 1) + " ===");

            System.out.println("Ingrese la patente:");
            patentes[i] = datos.next();

            System.out.println("Ingrese el nombre y apellido del chofer:");
            datos.nextLine(); // limpia el buffer antes de leer texto con espacios
            choferes[i] = datos.nextLine();

            String carga;
            do {
                System.out.println("Ingrese el tipo de carga (madera, yerba o te):");
                carga = datos.nextLine().trim().toLowerCase();
                if (!carga.equals("madera") && !carga.equals("yerba") && !carga.equals("te")) {
                    System.out.println("Carga inválida. Debe ser: madera, yerba o te.");
                }
            } while (!carga.equals("madera") && !carga.equals("yerba") && !carga.equals("te"));
            tiposCarga[i] = carga;

            if (carga.equals("te")) {
                camionesConTe++;
            }

            System.out.println("Ingrese la hora de egreso (ej: 14:30):");
            horasEgreso[i] = datos.nextLine();

            System.out.println();
        }

        // Mostrar todos los datos
        System.out.println("\n========= LISTADO DE CAMIONES =========");
        for (int i = 0; i < CANTIDAD_CAMIONES; i++) {
            System.out.println("Camión N° " + (i + 1));
            System.out.println("Patente: " + patentes[i]);
            System.out.println("Chofer: " + choferes[i]);
            System.out.println("Carga: " + tiposCarga[i]);
            System.out.println("Hora de egreso: " + horasEgreso[i]);
            System.out.println("-----------------------------------");
        }

        System.out.println("\nCantidad de camiones que cargaron té: " + camionesConTe);
    }
}