package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // 1. Instanciación
        CamionDeReparto camion = new CamionDeReparto("C1", 50, 1000, true);
        BuqueCarga buque = new BuqueCarga("B1", 80, 5000, 50);

        // 2. Prueba de validación
        camion.setCombustible(-20);
        System.out.println("Combustible actual: " + camion.getCombustible()); // debe ser 0

        // 3. Polimorfismo
        ArrayList<Transporte> flota = new ArrayList<>();
        flota.add(camion);
        flota.add(buque);

        for (Transporte t : flota) {
            t.viajar(100);
        }

        // Mostrar datos
        System.out.println("\n=== RESULTADOS ===");
        camion.mostrarDatos();
        buque.mostrarDatos();

        // Método propio
        buque.atracarEnPuerto();
    }
}