package com.drones.gestion_drones;

public class Mision {
    private int id;
    private String destino;
    private String fecha;
    private double duracion;
    private Cliente cliente;
    private Piloto piloto;
    private DronCarga dron;

    public Mision(int id, String destino, String fecha, double duracion) {
        this.id = id;
        this.destino = destino;
        this.fecha = fecha;
        this.duracion = duracion;
    }

    public void asignarCliente(Cliente cliente) { this.cliente = cliente; }
    public void asignarPiloto(Piloto piloto) { this.piloto = piloto; }
    public void asignarDron(DronCarga dron) { this.dron = dron; }

    public void iniciar() {
        System.out.println("Misión iniciada hacia " + destino);
    }

    public void finalizar() {
        System.out.println("Misión finalizada.");
    }

    public String mostrarInfo() {
        return "Destino: " + destino + "\nFecha: " + fecha + "\nDuración: " + duracion + " horas";
    }
}