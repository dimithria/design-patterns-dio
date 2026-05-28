# Sistema de Processamento de Pedidos 📦

Um projeto educacional em **Java** que demonstra a implementação prática de **5 Design Patterns essenciais** trabalhando em conjunto para criar um sistema de processamento de pedidos robusto, desacoplado e escalável.

---

## 📋 Descrição do Projeto

Este projeto implementa um **sistema completo de processamento de pedidos** que simula operações reais de:

- Criação de diferentes tipos de pedidos (Físico e Digital)
- Cálculo dinâmico de frete com diferentes estratégias
- Notificações automáticas para múltiplos sistemas
- Gerenciamento centralizado de configurações

O foco principal é demonstrar como os padrões de design trabalham juntos para resolver problemas de acoplamento, rigidez e dificuldade de manutenção.

---

## 🏗️ Padrões de Design Implementados

### 1️⃣ **Singleton** - Configuração Única e Global

**Localização:** `singleton/ConfiguracaoSistema.java`

**Problema Resolvido:** Múltiplas instâncias de configuração causam inconsistência de dados.

**Solução:** Garante uma única instância da classe de configuração acessível globalmente.

```java
// Uso
ConfiguracaoSistema config = ConfiguracaoSistema.getInstancia();
String versao = config.getVersaoSistema(); // "1.0"
String moeda = config.getMoeadaPadrao();   // "BRL"
```

**Benefícios:**

- ✅ Evita múltiplas instâncias
- ✅ Compartilhamento centralizado de dados
- ✅ Economia de recursos

---

### 2️⃣ **Factory** - Criação Flexível de Objetos

**Localização:** `factory/PedidoFactory.java`

**Problema Resolvido:** Código cliente precisa saber qual classe concreta instanciar, criando forte acoplamento.

**Solução:** Centraliza a lógica de criação de diferentes tipos de pedidos.

```java
// Sem Factory (acoplado)
if (tipo.equals("FÍSICO")) {
    pedido = new PedidoFisico(id, peso);
} else if (tipo.equals("DIGITAL")) {
    pedido = new PedidoDigital(id, link);
}

// Com Factory (desacoplado)
Pedido pedido = PedidoFactory.criarPedido(tipo, id, parametro);
```

**Benefícios:**

- ✅ Desacoplamento do código cliente
- ✅ Fácil adição de novos tipos de pedidos
- ✅ Centralização da lógica de criação

**Tipos Suportados:**

- `FÍSICO` - Pedidos com entrega física
- `DIGITAL` - Pedidos com download de produtos

---

### 3️⃣ **Strategy** - Troca Dinâmica de Algoritmos

**Localização:** `strategy/CalculadoraFrete.java`

**Problema Resolvido:** Múltiplas formas de calcular frete criam grandes blocos de if/else ou muitas subclasses.

**Solução:** Define uma família de algoritmos encapsulados e permite trocar entre eles em tempo de execução.

```java
// Seleção de estratégia em tempo de execução
CalculadoraFrete frete;
if (tipoFrete.equals("NORMAL")) {
    frete = new FreteNormal();
} else if (tipoFrete.equals("EXPRESSO")) {
    frete = new FreteExpresso();
}

double valor = frete.calcular(peso, distancia);
```

**Estratégias Implementadas:**

| Estratégia         | Cálculo           | Descrição              |
| ------------------ | ----------------- | ---------------------- |
| **Frete Normal**   | R$2/kg + R$0.5/km | 7 dias úteis           |
| **Frete Expresso** | R$5/kg + R$1.0/km | 2 dias úteis           |
| **Frete Grátis**   | R$0               | Compras acima de R$200 |

**Benefícios:**

- ✅ Algoritmos isolados e testáveis
- ✅ Fácil adicionar novas estratégias
- ✅ Seleção dinâmica em tempo de execução

---

### 4️⃣ **Observer** - Notificações Desacopladas

**Localização:** `observer/SujeitoPedido.java`

**Problema Resolvido:** O sistema de pedidos fica acoplado a múltiplos sistemas de notificação (email, SMS, estoque).

**Solução:** Define uma relação um-para-muitos onde o pedido (sujeito) notifica automaticamente todos os observadores registrados sobre mudanças de estado.

```java
// Registrar observadores
SujeitoPedido sujeito = new SujeitoPedido("PED-001");
sujeito.adicionarObservador(new NotificadorEmail());
sujeito.adicionarObservador(new NotificadorSms());
sujeito.adicionarObservador(new NotificadorEstoque());

// Ao mudar estado, todos são notificados automaticamente
sujeito.setStatus("PAGO", 150.00);
```

**Observadores Implementados:**

1. **NotificadorEmail** - Envia notificação por email
2. **NotificadorSms** - Envia notificação por SMS
3. **NotificadorEstoque** - Atualiza sistema de estoque

**Benefícios:**

- ✅ Baixo acoplamento entre componentes
- ✅ Fácil adicionar novos observadores
- ✅ Respeita o Princípio da Responsabilidade Única

---

### 5️⃣ **Facade** - Interface Simplificada

**Localização:** `facade/ProcessadorPedidoFacade.java`

**Problema Resolvido:** Código cliente precisa interagir com múltiplos subsistemas complexos (Factory, Observer, Strategy, Singleton).

**Solução:** Fornece uma interface unificada e simplificada que orquestra todos os subsistemas internamente.

```java
// Sem Facade (cliente vê toda complexidade)
Pedido pedido = PedidoFactory.criarPedido(...);
CalculadoraFrete frete = new FreteNormal();
SujeitoPedido sujeito = new SujeitoPedido(...);
sujeito.adicionarObservador(...);
// ... muito código complexo

// Com Facade (simples e limpo)
ProcessadorPedidoFacade facade = new ProcessadorPedidoFacade();
facade.processarPedidoCompleto(...);
```

**O que a Facade Orquestra:**

1. ✅ Criação do pedido (Factory)
2. ✅ Acesso às configurações globais (Singleton)
3. ✅ Seleção e aplicação da estratégia de frete (Strategy)
4. ✅ Configuração de observadores e notificações (Observer)
5. ✅ Cálculo do valor total

**Benefícios:**

- ✅ Interface simplificada para o cliente
- ✅ Reduz acoplamento entre subsistemas
- ✅ Ponto único de entrada para operações complexas
- ✅ Fácil manutenção e evolução

---

## 📁 Estrutura do Projeto

```
sistema-processamento-de-pedidos/
│
├── src/com/empresa/pedidos/
│   ├── Main.java                      # Ponto de entrada
│   │
│   ├── facade/
│   │   └── ProcessadorPedidoFacade.java    # Orquestra todos os subsistemas
│   │
│   ├── factory/
│   │   ├── Pedido.java                # Interface base
│   │   ├── PedidoFactory.java         # Factory de pedidos
│   │   ├── PedidoFisico.java          # Pedido com entrega física
│   │   └── PedidoDigital.java         # Pedido digital/download
│   │
│   ├── observer/
│   │   ├── ObservadorPedido.java      # Interface do observador
│   │   ├── SujeitoPedido.java         # Sujeito que notifica
│   │   ├── NotificadorEmail.java      # Observador: Email
│   │   ├── NotificadorSms.java        # Observador: SMS
│   │   └── NotificadorEstoque.java    # Observador: Estoque
│   │
│   ├── strategy/
│   │   ├── CalculadoraFrete.java      # Interface da estratégia
│   │   ├── FreteNormal.java           # Estratégia: Frete normal
│   │   ├── FreteExpresso.java         # Estratégia: Frete expresso
│   │   └── FreteGratis.java           # Estratégia: Frete grátis
│   │
│   └── singleton/
│       └── ConfiguracaoSistema.java   # Singleton de configuração
│
└── README.md                           # Este arquivo
```

---

## 🚀 Como Funciona

### Fluxo de Processamento de um Pedido

```mermaid
graph TD
    A["📥 Cliente chama Facade"] --> B["🏭 Factory cria Pedido"]
    B --> C["⚙️ Singleton obtém Config"]
    C --> D["📊 Strategy calcula Frete"]
    D --> E["👁️ Observer notifica Sistemas"]
    E --> F["✅ Pedido Processado"]
```

### Exemplo Passo a Passo

```java
ProcessadorPedidoFacade facade = new ProcessadorPedidoFacade();

facade.processarPedidoCompleto(
    "FÍSICO",              // Tipo de pedido
    "PED-001",             // ID
    2.5,                   // Peso em KG (para pedido físico)
    150.00,                // Valor base
    2.5,                   // Peso para cálculo de frete
    100.00,                // Distância em KM
    "NORMAL"               // Tipo de frete
);
```

**O que acontece internamente:**

1. **Factory** cria `PedidoFisico(2.5 kg)`
2. **Singleton** obtém versão do sistema (1.0) e moeda padrão (BRL)
3. **Strategy** seleciona `FreteNormal`: R$2/kg + R$0.5/km = R$55
4. **Cálculo Total:** R$150 (valor base) + R$55 (frete) + 18% imposto = R$242.40
5. **Observer** notifica:
   - 📧 NotificadorEmail
   - 📱 NotificadorSms
   - 📦 NotificadorEstoque

---

## 💻 Como Executar

### Pré-requisitos

- Java 8 ou superior
- IDE (IntelliJ IDEA, Eclipse) ou linha de comando

### Via IDE

1. Abra o projeto em sua IDE
2. Clique em `Main.java`
3. Execute (Run ou pressione Shift+F10 no IntelliJ)

### Via Linha de Comando

```bash
# Compilar
javac -d bin src/com/empresa/pedidos/**/*.java

# Executar
java -cp bin com.empresa.pedidos.Main
```

### Saída Esperada

```
╔════════════════════════════════════════════════════════════╗
║     SISTEMA DE PROCESSAMENTO DE PEDIDOS                    ║
║     Demonstração de 5 Design Patterns                      ║
╚════════════════════════════════════════════════════════════╝

>>>  DEMONSTRAÇÃO DO SINGLETON  <<<
Mesma instância? true

============================================================
 PROCESSANDO PEDIDO PED-001
============================================================
[FACTORY] Criando pedido do tipo: FÍSICO
Tipo: FÍSICO

[Configuração] Versão: 1.0| Moeda: BRL

[Strategy] Frete Normal (7 dias úteis)
Valor do Frete: R$55.00
Total de Pedidos: R$242.40

-- Processando --

[OBSERVER] Pedido PED-001mudou para: PAGO
[Email] Pedido PED-001: PAGO | Total: R$ 242.40
[SMS] Pedido PED-001: PAGO | Total: R$ 242.40
[Estoque] Pedido PED-001: PAGO | Total: R$ 242.40

============================================================
 PEDIDO PED-001 CONCLUÍDO
============================================================
```

---

## 🎓 Conceitos Aprendidos

### Desacoplamento

Os padrões garantem que componentes não dependem diretamente uns dos outros:

- Factory desacopla a criação
- Observer desacopla as notificações
- Strategy desacopla os algoritmos
- Facade desacopla a orquestração

### Responsabilidade Única

Cada classe tem uma responsabilidade bem definida:

- `PedidoFisico` → Lógica de pedido físico
- `FreteNormal` → Cálculo de frete normal
- `NotificadorEmail` → Envio de email

### Extensibilidade

Adicionar novas funcionalidades é fácil:

- Novo tipo de pedido? Implemente `Pedido`
- Novo tipo de frete? Implemente `CalculadoraFrete`
- Novo notificador? Implemente `ObservadorPedido`

### Open/Closed Principle

O código está aberto para extensão mas fechado para modificação.

---

## 🔄 Fluxo Detalhado por Padrão

### Singleton - Garantia de Uma Única Instância

```
ConfiguracaoSistema config1 = ConfiguracaoSistema.getInstancia();
ConfiguracaoSistema config2 = ConfiguracaoSistema.getInstancia();
// config1 == config2 ✅ Sempre a mesma instância
```

### Factory - Criação Centralizada

```
String tipo = "FÍSICO";
// Cliente não precisa saber como criar PedidoFisico
Pedido pedido = PedidoFactory.criarPedido(tipo, "PED-001", 2.5);
// Factory cuida de todo o processo de instanciação
```

### Strategy - Algoritmos Plugáveis

```
CalculadoraFrete frete = selecionarEstrategia("NORMAL");
double valor = frete.calcular(peso, distancia);
// Trocar para EXPRESSO? Apenas mude a seleção!
```

### Observer - Notificações Automáticas

```
SujeitoPedido sujeito = new SujeitoPedido("PED-001");
sujeito.adicionarObservador(new NotificadorEmail());
sujeito.adicionarObservador(new NotificadorSms());

// Automaticamente notifica ambos
sujeito.setStatus("PAGO", 150.00);
```

### Facade - Interface Simplificada

```
// Cliente vê apenas um método simples
facade.processarPedidoCompleto(tipo, id, param, valor, peso, dist, frete);
// Internamente, Facade orquestra Factory + Strategy + Observer + Singleton
```

---

## 📚 Recursos Educacionais

Este projeto é ideal para:

- ✅ Aprender Design Patterns na prática
- ✅ Entender como padrões trabalham juntos
- ✅ Melhorar a arquitetura de código Java
- ✅ Preparação para entrevistas técnicas
- ✅ Estudos em cursos de Engenharia de Software

---

## 🎯 Próximas Melhorias (Sugestões)

1. **Persistência** - Adicionar banco de dados para armazenar pedidos
2. **API REST** - Expor o sistema através de endpoints HTTP
3. **Testes Unitários** - JUnit e Mockito
4. **Logging** - SLF4J ou Log4j para rastreamento
5. **Decorador** - Adicionar funcionalidades extras a pedidos
6. **Template Method** - Padronizar processos mais complexos
7. **Builder** - Criar pedidos complexos com mais configurações

---

## 📄 Autor

Projeto educacional desenvolvido para demonstração de Design Patterns em Java.

---

## 📝 Licença

Este projeto é fornecido como material educacional.

---

## 🤝 Contribuições

Sinta-se livre para estender este projeto e adicionar novos padrões ou funcionalidades!

---

**Última atualização:** 2026  
**Versão:** 1.0
