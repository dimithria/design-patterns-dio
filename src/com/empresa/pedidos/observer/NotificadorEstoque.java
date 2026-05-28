package com.empresa.pedidos.observer;

/**
 * OBSERVER - atualizador de estoque
 */

public class NotificadorEstoque implements ObservadorPedido {

    @Override
    public void atualizar(String idPedido, String status, double valorTotal) {
        if ("PAGO".equals(status)) {
            System.out.println("[Estoque] Reservando Itens do Pedido " + idPedido);

        } else if ("ENVIADO".equals(status)) {
            System.out.println("[Estoque] Baixando Itens do Estoque para Pedido " + idPedido);
        }
    }

    @Override
    public String getNome() {
        return "Controle de Estoque";
    }
}
