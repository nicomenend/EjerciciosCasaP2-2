package org.example;

public class Campania {
    private String nombre;
    private double presupuestoBase;

    public Campania(String nombre, double presupuestoBase) {
        this.nombre = nombre;
        this.presupuestoBase = presupuestoBase;
    }

    public double getPresupuestoBase() {
        return presupuestoBase;
    }

    public double calcularCosto() {
        return presupuestoBase;
    }

    public String mostrarInformacion() {
        return "Nombre: " + nombre + ", Presupuesto base: $" + presupuestoBase;
    }
}