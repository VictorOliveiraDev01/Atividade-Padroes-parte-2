# Resumo Técnico: Padrões de Projeto – PedidoOnline

## Padrões Implementados

### 1. Singleton
- **Propósito:** Garantir uma única instância de uma classe.
- **Aplicação:** Carrinho de compras.
- **Problema resolvido:** Evita múltiplas instâncias de carrinho em diferentes partes do sistema.
- **Benefícios:** Simplifica controle de estado compartilhado, fácil manutenção.
- **Como seria sem ele:** Poderiam existir múltiplos carrinhos inconsistentes, código mais difícil de manter.

### 2. Factory Method
- **Propósito:** Criar objetos sem expor a lógica de criação.
- **Aplicação:** Pagamento (Cartão de Crédito, Boleto).
- **Problema resolvido:** Centraliza criação de pagamentos, facilita extensão.
- **Benefícios:** Facilita adicionar novos tipos de pagamento.
- **Como seria sem ele:** Cliente teria que conhecer todas as classes concretas, acoplamento maior.

### 3. Strategy
- **Propósito:** Permitir variar algoritmos em tempo de execução.
- **Aplicação:** Cálculo de frete.
- **Problema resolvido:** Alterna entre frete normal e expresso sem if/else.
- **Benefícios:** Código flexível e extensível.
- **Como seria sem ele:** Código cheio de condições e difícil de manter.

### 4. Observer
- **Propósito:** Notificar objetos sobre mudanças de estado.
- **Aplicação:** Pedido notificando Cliente e Estoque.
- **Problema resolvido:** Comunicação desacoplada entre objetos.
- **Benefícios:** Permite adicionar novos observadores facilmente.
- **Como seria sem ele:** Código acoplado, notificações manuais espalhadas pelo sistema.
