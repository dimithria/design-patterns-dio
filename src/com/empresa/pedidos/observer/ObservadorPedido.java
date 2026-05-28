package com.empresa.pedidos.observer;

/**
 * Define o contrato para todos os observadores de pedido
 */
public interface ObservadorPedido {
    void atualizar(String idPedido, String status, double valorTotal);
    String getNome();
}
