package com.empresa.pedidos.facade;

import com.empresa.pedidos.factory.Pedido;
import com.empresa.pedidos.factory.PedidoFactory;
import com.empresa.pedidos.observer.*;
import com.empresa.pedidos.singleton.ConfiguracaoSistema;
import com.empresa.pedidos.strategy.CalculadoraFrete;
import com.empresa.pedidos.strategy.FreteNormal;
import com.empresa.pedidos.strategy.FreteExpresso;
import com.empresa.pedidos.strategy.FreteGratis;

/**
 * FACADE
 * Problema: O cliente precisa interagir com múltiplos subsistemas complexos
 * (FACTORY, OBSERVER, STRATEGY, SINGLETON) de forma desorganizada.
 * Solução: Fornece uma interface 'unificada' e simplificada que orquestra todos os subsistemas.
 * Com isso o código cliente fica mais limpo, reduz o acoplamento, fácil manutenção, ponto único
 * de entrada.
 */

public class ProcessadorPedidoFacade {

    private ConfiguracaoSistema config;

    public ProcessadorPedidoFacade() {
        this.config = ConfiguracaoSistema.getInstancia();
    }

    /**
     * Metodo principal que orquestra TODO o processamento de um pedido.
     * O cliente chama apenas esse metodo - toda a complexidade está escondida.
     */
    public void processarPedidoCompleto(String tipo, String id, Object parametroExtra, double valorBase, double peso, double distancia, String tipoFrete) {
        System.out.println("\n " + "=".repeat(60));
        System.out.println(" PROCESSANDO PEDIDO " + id);
        System.out.println("=".repeat(60));

        // FACTORY - cria o pedido
        Pedido pedido = PedidoFactory.criarPedido(tipo, id, parametroExtra);
        System.out.println("Tipo: " + pedido.getTipo());

        // SINGLETON - usa a configuraço global
        System.out.println("\n[Configuração] Versão: " + config.getVersaoSistema() + "| Moeda: " + config.getMoeadaPadrao());

        // STRATEGY - seleciona e aplica a estrategia de frete
        CalculadoraFrete frete = selecionarEstrategiaFrete(tipoFrete, valorBase);
        double valorFrete = frete.calcular(peso, distancia);
        System.out.println("\n[Strategy] " + frete.getDescricao());
        System.out.println("Valor do Frete: R$" + String.format("%.2f", valorFrete));

        // calcular Valor Total
        double totalPedido = pedido.calcularTotal(valorBase) + valorFrete;
        System.out.println(" Total de Pedidos: R$" + String.format("%.2f", totalPedido));

        // OBSERVER - configurar notificações
        SujeitoPedido sujeito = new SujeitoPedido(id);
        sujeito.adicionarObservador(new NotificadorEmail());
        sujeito.adicionarObservador(new NotificadorSms());
        sujeito.adicionarObservador(new NotificadorEstoque());

        // Processa o pedido e notificar os observadores em cada etapa
        System.out.println("\n-- Processando --");
        pedido.processar();

        sujeito.setStatus("PAGO", totalPedido);
        sujeito.setStatus("ENVIADO", totalPedido);
        sujeito.setStatus("ENTREGUE", totalPedido);

        System.out.println("\n" + "=".repeat(60));
        System.out.println(" PEDIDO " + id + " CONCLUÍDO");
        System.out.println("=".repeat(60));
    }

    private CalculadoraFrete selecionarEstrategiaFrete(String tipo, double valorBase) {
        switch (tipo.toUpperCase()) {
            case "EXPRESSSO":
                return new FreteExpresso();

            case "GRATIS":
                return new FreteGratis();

            case "NORMAL":
                return new FreteNormal();

            default:
                // frete para todas as compras acima de R$200
                if (valorBase > 200.0) {
                    System.out.println("[Strategy] Compra acima de R$200 -> Frete Grátis aplicado!");
                    return new FreteGratis();
                }
                return new FreteNormal();
        }
    }
}
