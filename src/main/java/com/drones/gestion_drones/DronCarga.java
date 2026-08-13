package com.drones.gestion_drones;

public class DronCarga extends Dron {

    private double capacidadCarga;

    public DronCarga() {
    }

    public DronCarga(int id, String modelo,
                     double autonomia, double capacidadCarga) {

        super(id, modelo, autonomia);
        this.capacidadCarga = capacidadCarga;
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    @Override
    public double calcularAutonomia() {
    	return getAutonomia() - (capacidadCarga * 0.5);
    }

    @Override
    public String toString() {
        return "Dron de carga: " + getModelo()
                + " - Capacidad: " + capacidadCarga + " kg";
    }
}