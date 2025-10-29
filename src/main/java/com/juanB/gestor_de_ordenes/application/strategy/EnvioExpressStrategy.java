package com.juanB.gestor_de_ordenes.application.strategy;

import org.springframework.stereotype.Component;

@Component("express")
public class EnvioExpressStrategy implements CalculoEnvioStrategy {


    @Override
    public double calcularCostoEnvio(double peso) {
        double costoBase = 10.0; // Costo base para envío express
        double costoPorKg = 5.0; // Costo adicional por kilogramo
        return costoBase + (costoPorKg * peso);
    }

    @Override
    public String obtenerMetodoEnvio() {
        return "Express 24h";
    }
}
