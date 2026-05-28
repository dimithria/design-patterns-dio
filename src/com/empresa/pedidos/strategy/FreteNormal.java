package com.empresa.pedidos.strategy;

/**
 * STRATEGY
 * custo baixo, 7 dias
 */
public class FreteNormal implements CalculadoraFrete {

    @Override
    public double calcular(double peso, double distancia) {
        return (peso * 2.0) + (distancia * 0.5); // R$2/kg + R$0,5/km
    }

    @Override
    public String getDescricao() {
        return "Frete Normal (7 dias úteis)";
    }
}
