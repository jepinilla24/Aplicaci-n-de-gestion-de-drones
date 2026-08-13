package com.drones.gestion_drones;

public class Piloto extends Persona {

    private String licencia;
    private double horasVuelo;

    public Piloto() {
    }

    public Piloto(int id, String nombre, String documento,
                  String telefono, String licencia,
                  double horasVuelo) {

        super(id, nombre, documento, telefono);
        this.licencia = licencia;
        this.horasVuelo = horasVuelo;
    }

    public String getLicencia() {
        return licencia;
    }

    public double getHorasVuelo() {
        return horasVuelo;
    }

    public boolean operarDron() {
        return horasVuelo >= 10;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Piloto: " + getNombre());
        System.out.println("Licencia: " + licencia);
        System.out.println("Horas de vuelo: " + horasVuelo);
    }

    @Override
    public String toString() {
        return getNombre() + " - Licencia: " + licencia;
    }
}