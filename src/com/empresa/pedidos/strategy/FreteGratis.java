package com.empresa.pedidos.strategy;

/**
 * STRATEGY
 * sem custo, para compras acima de determinado valor.
 */

public class FreteGratis implements CalculadoraFrete{

    @Override
    public double calcular(double peso, double distancia) {
        return 0.0; // gratuito
    }

    @Override
    public String getDescricao() {
        return "Frete Grátis (10-15 dias úteis)";
    }
}
