package org.example;

public class CampaniaInfluencers extends Campania {
    private double pagoInfluencer;

    public CampaniaInfluencers(String nombre, double presupuestoBase, double pagoInfluencer) {
        super(nombre, presupuestoBase);
        this.pagoInfluencer = pagoInfluencer;
    }

    @Override
    public double calcularCosto() {
        return getPresupuestoBase() + pagoInfluencer;
    }

    @Override
    public String mostrarInformacion() {
        return "Influencers - " + super.mostrarInformacion()
                + ", Pago al influencer: $" + pagoInfluencer
                + ", Costo: $" + calcularCosto();
    }
}