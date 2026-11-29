package org.example;

public class CampaniaRedes extends Campania {
    private double costoPublicidad;

    public CampaniaRedes(String nombre, double presupuestoBase, double costoPublicidad) {
        super(nombre, presupuestoBase);
        this.costoPublicidad = costoPublicidad;
    }

    @Override
    public double calcularCosto() {
        return getPresupuestoBase() + costoPublicidad;
    }

    @Override
    public String mostrarInformacion() {
        return "Redes - " + super.mostrarInformacion()
                + ", Costo de publicidad: $" + costoPublicidad
                + ", Costo: $" + calcularCosto();
    }
}