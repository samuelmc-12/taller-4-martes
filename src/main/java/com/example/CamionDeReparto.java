package com.example;

public class CamionDeReparto extends Transporte {

    private boolean tieneRefrigeracion;

    public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {
        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }


    @Override
    public void viajar(int distancia) {
        double consumo;

        if (tieneRefrigeracion) {
            consumo = (distancia / 10.0) * 2;
        } else {
            consumo = distancia / 10.0;
        }

        double nuevoCombustible = getCombustible() - consumo;

        if (nuevoCombustible < 0) {
            setCombustible(0);
        } else {
            setCombustible(nuevoCombustible);
        }
    }
}