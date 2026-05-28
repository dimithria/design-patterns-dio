package com.empresa.pedidos.singleton;

/**
 * SINGLETON
 * Problema: Múltiplas instâncias de configuração causam incosistência e deperdício de memória.
 * Solução: Garante uma única instância global acessível por toda a aplicação.
 * Evita múltiplas instâncias de configuração, garantindo consistência e economia de recursos.
 **/

public class ConfiguracaoSistema {

    // ÚNICA INSTÂNCIA
    private static final ConfiguracaoSistema INSTANCIA = new ConfiguracaoSistema();

    // DADOS DA CONFIGURAÇÃO QUE SERÃO COMPARTILHADOS
    private String versaoSistema;
    private String moeadaPadrao;
    private double taxaImposto;

    // CONSTRUTOR PRIVADO QUE VAI IMPEDIR CRIAÇÃO EXTERNA
    private ConfiguracaoSistema() {
        this.versaoSistema = "1.0";
        this.moeadaPadrao = "BRL";
        this.taxaImposto = 0.18; // imposto 18%

        System.out.println("[SINGLETON] Configuração do Sistema Inicializada");
    }

    // PONTO DE ACESSO À INSTÂNCIA ÚNICA - GLOBAL
    public static ConfiguracaoSistema getInstancia() {
        return INSTANCIA;
    }

    // GETTERS E SETTERS
    public String getVersaoSistema() {
        return versaoSistema;
    }

    public String getMoeadaPadrao() {
        return moeadaPadrao;
    }

    public double getTaxaImposto() {
        return taxaImposto;
    }

    public void setTaxaImposto(double taxa) {
        this.taxaImposto = taxa;
        System.out.println("[SINGLETON] Taxa de Imposto atualizado para: " + (taxa * 100) + "%");
    }
}


