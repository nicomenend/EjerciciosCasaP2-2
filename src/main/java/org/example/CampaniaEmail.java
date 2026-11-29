package org.example;

public class CampaniaEmail extends Campania {
    private int cantidadCorreos;

    public CampaniaEmail(String nombre, double presupuestoBase, int cantidadCorreos) {
        super(nombre, presupuestoBase);
        this.cantidadCorreos = cantidadCorreos;
    }

    @Override
    public double calcularCosto() {
        // Cada correo cuesta $0.05
        return getPresupuestoBase() + cantidadCorreos * 0.05;
    }

    @Override
    public String mostrarInformacion() {
        return "Email - " + super.mostrarInformacion()
                + ", Cantidad de correos: " + cantidadCorreos
                + ", Costo: $" + calcularCosto();
    }
}