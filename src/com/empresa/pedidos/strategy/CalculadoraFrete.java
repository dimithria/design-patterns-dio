package com.empresa.pedidos.strategy;

/**
 * Define contrato para diferentes algoritmos de frete.
 */
public interface CalculadoraFrete {
    double calcular(double peso, double distancia);
    String getDescricao();
}
