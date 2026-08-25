package com.example;
public class CamionDeReparto extends Transporte {
    private boolean tieneRefrigeracion;

    public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {
        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    @Override
    public void viajar(int distancia) {
        double consumo = distancia / 10.0;
        if (tieneRefrigeracion) {
            consumo *= 2; // doble consumo si hay refrigeración
        }
        setCombustible(getCombustible() - consumo);
    }
}
