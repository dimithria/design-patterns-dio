package com.empresa.pedidos.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * OBSERVER é o Sujeito
 * Problema: O sistema de pedido ficaria fortemente acoplado a múltiplos sistemas de notificação como:
 * email, sms, estoque, ...
 * Solução: O pedido notifica os observadores automaticamente quando muda de estado.
 * Logo terá baixo acoplamentp, fácil adção de novos notificadores, respeito ao
 * Princípio da Responsabilidade Única
 */
public class SujeitoPedido {
    private List<ObservadorPedido> observadores = new ArrayList<>();
    private String idPedido;
    private String status;
    private double valorTotal;

    public SujeitoPedido(String idPedido) {
        this.idPedido = idPedido;
        this.status = "CRIADO";
    }

    // add novo observador
    public void adicionarObservador(ObservadorPedido obs) {
        observadores.add(obs);
        System.out.println("[OBSERVER] '" + obs.getNome() + "' inscrito para notificações");
    }

    // remover um observador
    public void removerObservador(ObservadorPedido obs) {
        observadores.remove(obs);
        System.out.println("[OBSERVER] '" + obs.getNome() + "' removido das notificações");
    }

    // notifica todos os observadores sobre mudanças de estado
    public void setStatus(String novoStatus, double valorTotal) {
        this.status = novoStatus;
        this.valorTotal = valorTotal;
        System.out.println("\n[OBSERVER] Pedido " + idPedido + "mudou para: " + novoStatus);

        notificarObservadores();
    }

    public void notificarObservadores() {
        for (ObservadorPedido obs : observadores) {
            obs.atualizar(idPedido, status, valorTotal);
        }
    }

    public String getIdPedido() {
        return idPedido;
    }
    public String getStatus() {
        return status;
    }
}
