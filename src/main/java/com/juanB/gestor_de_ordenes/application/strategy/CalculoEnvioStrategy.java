package com.juanB.gestor_de_ordenes.application.strategy;

public interface CalculoEnvioStrategy {
    double calcularCostoEnvio(double peso);
    String obtenerMetodoEnvio();
}
