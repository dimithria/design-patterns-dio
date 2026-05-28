package com.empresa.pedidos.factory;

/**
 * FACTORY
 * Problema: Código cliente precisa saber QUAL CLASSE concreta instanciar, criando forte acoplamento e
 * dificultando a adição de novos tipos.
 * Solução: Centralizar a criação de objetos em um fábrica.
 * Desacomplando, fácil extensão e centraliza a lógica da criação.
 */

public class PedidoFactory {

    public static Pedido criarPedido(String tipo, String id, Object parametroExtra) {

        System.out.println("[FACTORY] Criando pedido do tipo: " +tipo);

        switch (tipo.toUpperCase()) {
            case "FÍSICO":
                double peso = (parametroExtra instanceof Number) ? ((Number) parametroExtra).doubleValue() : 1.0;
                return new PedidoFisico(id, peso);

            case "DIGITAL":
                String link = (parametroExtra instanceof String) ? (String) parametroExtra : "https://download.padrao.com";
                return new PedidoDigital(id, link);

            default:
                throw new IllegalArgumentException("Tipo de pedido desconhecido: " +tipo);
        }
    }
}
