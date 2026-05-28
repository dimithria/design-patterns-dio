package com.empresa.pedidos.observer;

/**
 * OSBERVER - notificador por Email
 */
public class NotificadorEmail implements ObservadorPedido {

    @Override
    public void atualizar(String idPedido, String status, double valorTotal) {
        System.out.println("[Email] Pedido " + idPedido + ": " + status + " | Total: R$ " + String.format("%.2f", valorTotal));
    }

    @Override
    public String getNome() {
        return "Serviço de Email";
    }
}
