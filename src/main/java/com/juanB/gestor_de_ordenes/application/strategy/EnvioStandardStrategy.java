package com.juanB.gestor_de_ordenes.application.strategy;

import org.springframework.stereotype.Component;

@Component("standard")
public class EnvioStandardStrategy implements CalculoEnvioStrategy {
    @Override
    public double calcularCostoEnvio(double peso) {
        double costoBase = 5.0; // Costo base para envío standard
        double costoPorKg = 2.0; // Costo adicional por kilogramo
        return costoBase + (costoPorKg * peso);
    }

    @Override
    public String obtenerMetodoEnvio() {
        return "Standard 3-5 días";
    }
}
