package com.empresa.pedidos.strategy;

/**
 * STRATEGY
 * custo alto, 2 dias
 */
public class FreteExpresso implements CalculadoraFrete {

    @Override
    public double calcular(double peso, double distancia) {
        return (peso * 5.0) + (distancia * 1.5) + 15.0; //taxa fixa extra
    }

    @Override
    public String getDescricao() {
        return "Frete Expresso (2 dias úteis)";
    }
}
