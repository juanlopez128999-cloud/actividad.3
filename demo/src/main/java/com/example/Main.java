package com.example;

import java.util.ArrayList;
import java.util.Collection;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciación segura
        CamionDeReparto camion = new CamionDeReparto("CAM-001", 80, 5000, true);
        BuqueCarga buque = new BuqueCarga();

        // 2. Prueba de fuego (validación del setter)
        camion.setCombustible(-20);
        System.out.println("Combustible actual del camión: " + camion.getCombustible()); // debe ser 0

        // 3. Demostración de polimorfismo
        ArrayList<Transporte> flota = new ArrayList<>();
        flota.add(camion);
        flota.addAll((Collection<? extends Transporte>) buque);

        for (Transporte t : flota) {
            t.viajar(100); // ambos viajan 100 km
            System.out.println("Transporte " + t.getIdTransporte() + " combustible restante: " + t.getCombustible());
        }

        // Métodos propios del buque
        buque.atracarEnPuerto();
        buque.mostrarDatos();
    }
}
