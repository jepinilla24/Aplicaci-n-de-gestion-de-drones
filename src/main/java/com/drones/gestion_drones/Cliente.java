package com.drones.gestion_drones;

public class Cliente extends Persona {

    private String correo;

    public Cliente() {
    }

    public Cliente(int id, String nombre, String documento,
                   String telefono, String correo) {

        super(id, nombre, documento, telefono);
        this.correo = correo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Cliente: " + getNombre());
        System.out.println("Correo: " + correo);
    }

    @Override
    public String toString() {
        return getNombre() + " - " + correo;
    }
}
