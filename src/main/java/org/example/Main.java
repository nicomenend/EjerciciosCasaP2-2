package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Campania redes = new CampaniaRedes("Promo Instagram", 300, 150);
        Campania email = new CampaniaEmail("Boletín mensual", 100, 2000);
        Campania influencers = new CampaniaInfluencers("Lanzamiento", 500, 400);

        PlanMarketing plan = new PlanMarketing();
        plan.agregarCampania(redes);
        plan.agregarCampania(email);
        plan.agregarCampania(influencers);

        System.out.println(plan.listarCampanias());
        System.out.println("Costo total del plan: $" + plan.calcularCostoTotal());
    }
}