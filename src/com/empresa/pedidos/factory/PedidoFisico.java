package com.empresa.pedidos.factory;

import com.empresa.pedidos.singleton.ConfiguracaoSistema;

/**
 * Pedido Fisico: produtos que precisam de envio.
 */

public class PedidoFisico implements Pedido {
    private String id;
    private double pesoKg;

    public PedidoFisico(String id, double pesoKg) {
        this.id = id;
        this.pesoKg = pesoKg;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getTipo() {
        return "FÍSICO";
    }

    @Override
    public double calcularTotal(double valorBase) {
        // SINGLETON PARA OBTER TAXA DE IMPOSTO
        double taxa = ConfiguracaoSistema.getInstancia().getTaxaImposto();
        double imposto = valorBase * taxa;
        double custoEnvio = pesoKg * 5.0; // cinco reais por kg
        return valorBase + imposto + custoEnvio;
    }

    @Override
    public void processar() {
        System.out.println("-> Empacotando produto físico (peso: " + pesoKg + "kg)");
        System.out.println("-> Geranco etiqueta de envio");
        System.out.println("-> Reservando no estoque");
    }
}
