package com.empresa.pedidos.observer;

/**
 * OBSERVER - notificação por SMS
 */
public class NotificadorSms implements ObservadorPedido {

    @Override
    public void atualizar(String idPedido, String status, double valorTotal) {
        System.out.println("[SMS] Pedido " + idPedido + " está " + status + ". Valor: R$" + String.format("%.2f", valorTotal));
    }

    @Override
    public String getNome() {
        return "Serviço de SMS";
    }
}
