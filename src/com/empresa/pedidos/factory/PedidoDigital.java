package com.empresa.pedidos.factory;

import com.empresa.pedidos.singleton.ConfiguracaoSistema;

/**
 * Pedido Digital: produto entregues online.
 */

public class PedidoDigital implements Pedido {

    private String id;
    private String linkDownload;

    public PedidoDigital(String id, String linkDownload) {
        this.id = id;
        this.linkDownload = linkDownload;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getTipo() {
        return "DIGITAL";
    }

    @Override
    public double calcularTotal(double valorBase) {
        double taxa = ConfiguracaoSistema.getInstancia().getTaxaImposto();
        double imposto = valorBase * taxa;
        // sem custo de envio para produtos digitais
        return valorBase + imposto;
    }

    @Override
    public void processar() {
        System.out.println("-> Gerando Lincença de Ativação");
        System.out.println("-> Enviando link: " + linkDownload);
        System.out.println("-> Liberando acesso imediado");
    }
}