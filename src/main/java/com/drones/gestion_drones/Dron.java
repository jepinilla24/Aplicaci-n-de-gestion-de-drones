package com.drones.gestion_drones;

public class Dron implements Operable, Mantenible {

    private int id;
    private String modelo;
    private double autonomia;
    private boolean estado;

    public Dron() {
    }

    public Dron(int id, String modelo, double autonomia) {
        this.id = id;
        this.modelo = modelo;
        this.autonomia = autonomia;
        this.estado = true;
    }

    public int getId() {
        return id;
    }

    public String getModelo() {
        return modelo;
    }

    public double getAutonomia() {
        return autonomia;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public double calcularAutonomia() {
        return autonomia;
    }

    @Override
    public boolean operarDron() {
        return estado;
    }

    @Override
    public void realizarMantenimiento() {
        estado = false;
        System.out.println("Mantenimiento realizado.");
        estado = true;
    }

    @Override
    public String toString() {
        return "Dron " + modelo + " - Autonomía: " + autonomia;
    }
}