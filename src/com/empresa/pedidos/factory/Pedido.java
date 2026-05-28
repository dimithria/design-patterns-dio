package com.empresa.pedidos.factory;

/**
 * Interface comum para todos os tipos de pedido.
 * Permitindo tratamento uniforme independete do tipo concreto.
 */

public interface Pedido {
    String getId();
    String getTipo();
    double calcularTotal(double valorBase);
    void processar();
}
