package com.example;

public class Transporte {
    private String idTransporte;
    private double combustible;
    public Transporte(String idTransporte, double combustible, double capacidadCarga) {
        this.idTransporte = idTransporte;
        this.combustible = combustible;
    }

    public double getCombustible() {
        return combustible;
    }


    public void setCombustible(double nivel) {
        if (nivel < 0) {
            this.combustible = 0;
        } else if (nivel > 100) {
            this.combustible = 100;
        } else {
            this.combustible = nivel;
        }
    }

    public void setCapacidadCarga(double carga) {
        if (carga < 0) {
            System.out.println("Error: La carga no puede ser negativa");
        } else {
        }
    }

    public void viajar(int distancia) {
        double consumo = distancia / 10.0; 
        combustible -= consumo;

        if (combustible < 0) {
            combustible = 0;
        }
    }

    public String getIdTransporte() {
        return idTransporte;
    }
}
