package org.example;

import java.util.ArrayList;

public class PlanMarketing {
    private ArrayList<Campania> campanias;

    public PlanMarketing() {
        campanias = new ArrayList<>();
    }

    public void agregarCampania(Campania campania) {
        campanias.add(campania);
    }

    public String listarCampanias() {
        String lista = "";
        for (Campania campania : campanias) {
            lista += campania.mostrarInformacion() + "\n";
        }
        return lista;
    }

    public double calcularCostoTotal() {
        double total = 0;
        for (Campania campania : campanias) {
            total += campania.calcularCosto();
        }
        return total;
    }
}