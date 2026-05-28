package com.empresa.pedidos;

import com.empresa.pedidos.facade.ProcessadorPedidoFacade;
import com.empresa.pedidos.singleton.ConfiguracaoSistema;

/**
 * MAIN - Demonstração
 *
 * Este projeto demonstra os 5 padrões de essencias trabalhando juntos
 * para criar um sistema de pedidos desacoplado e escalável
 *
 * Padrões Usados
 * 1. Singleton -> Configuração única e global;
 * 2. Factory   -> Criação fléxivel de pedido;
 * 3. Strategy  -> Troca dinâmica de algoritmos de frete;
 * 4. Observer  -> Notificações desacopladas;
 * 5. Facade    -> Interface simpleficada para o cliente*/

public class Main {

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE PROCESSAMENTO DE PEDIDOS                    ║");
        System.out.println("║     Demonstração de 5 Design Patterns                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");


        System.out.println("\n >>>  DEMONSTRAÇÃO DO SINGLETON  <<<");
        ConfiguracaoSistema config1 = ConfiguracaoSistema.getInstancia();
        ConfiguracaoSistema config2 = ConfiguracaoSistema.getInstancia();
        System.out.println("Mesma instância? " + (config1 == config2)); // true

        // facade
        ProcessadorPedidoFacade facade = new ProcessadorPedidoFacade();

        // 1 pedido fisico com frete normal
        facade.processarPedidoCompleto(
                "FÍSICO", // TIPO - FACTORY
                "PED-001",      // ID
                2.5,            // PESO KG
                150.00,         // VALOR BASE
                2.5,            // PESO PARA FRETE
                100.00,          // DISTANCIA KM
                "NORMAL"
        );

        // 2 pedido digital
        facade.processarPedidoCompleto(
                "DIGITAL",
                "PED-002",
                "https://download.empresa.com/curso-java.zip",
                299.90,
                0.0,
                0.0,
                "GRÁTIS"
        );

        // 3 pedido fisico com frete expresso
        facade.processarPedidoCompleto(
                "FÍSICO",
                "PED-003",
                5.0,
                250.00,
                5.0,
                500.0,
                "GRÁTIS"
        );

        System.out.println("\n Todos os pedidos processados com sucesso!");
        System.out.println("Versão do Sistema: " + config1.getVersaoSistema());
    }
}
