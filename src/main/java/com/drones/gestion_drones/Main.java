package com.drones.gestion_drones;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente(1, "Carlos Gómez", "12345678", "3001234567", "carlos@mail.com");
        Piloto piloto = new Piloto(1, "Ana López", "87654321", "3109876543", "LIC-9988", 15.0);
        DronCarga dron = new DronCarga(1, "Mavic Cargo", 2.5, 10.0);

        // Se pasan los datos de la misión directamente en el constructor
        Mision mision = new Mision(1, "Bogotá", "12/08/2026", 1.5);

        mision.asignarCliente(cliente);
        mision.asignarPiloto(piloto);
        mision.asignarDron(dron);

        mision.iniciar();
        dron.realizarMantenimiento();
        mision.finalizar();
    }
}