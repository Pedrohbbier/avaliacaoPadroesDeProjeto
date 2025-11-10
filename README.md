# Avaliação Prática - Design Patterns & SOLID Principles

## Questões:

### Questão 1:
**Problema**: Sistema de análise de risco com algoritmos intercambiáveis em tempo de execução.

**Padrão**: Strategy Pattern

**Justificativa**:
- Permite trocar algoritmos dinamicamente sem modificar o cliente
- Encapsula família de algoritmos relacionados
- Princípios SOLID aplicados:
  - **SRP**: Cada estratégia tem uma única responsabilidade
  - **OCP**: Aberto para extensão (novos algoritmos) fechado para modificação
  - **DIP**: Cliente depende de abstração, não de implementações concretas

### Questão 2:
**Problema**: Integração bidirecional entre sistema moderno e legado com interfaces incompatíveis.

**Padrão**: Adapter Pattern (Two-Way Adapter)

**Justificativa**:
- Permite que interfaces incompatíveis trabalhem juntas
- Mantém o código legado intocado
- Princípios SOLID aplicados:
  - **SRP**: Adapter tem responsabilidade única de converter interfaces
  - **ISP**: Interfaces segregadas para processador moderno e legado
  - **OCP**: Novo código não modifica o legado

### Questão 3:
**Problema**: Sistema de controle de usina nuclear com estados complexos (DESLIGADA, OPERACAO_NORMAL, ALERTA_AMARELO, ALERTA_VERMELHO, EMERGENCIA) e modo MANUTENCAO que sobreescreve estados temporariamente.

**Padrão**: State Pattern + Memento-like behavior

**Justificativa**:
- Encapsula comportamentos específicos de cada estado
- Facilita adição de novos estados sem modificar existentes
- Previne transições inválidas através de validações complexas em cada estado
- Implementa regras de transição automática baseadas em condições físicas
- EMERGENCIA só acessível via ALERTA_VERMELHO (prevenção de transições circulares perigosas)
- MANUTENCAO salva estado anterior para restauração posterior
- Princípios SOLID aplicados:
  - **SRP**: Cada estado gerencia seu próprio comportamento e validações
  - **OCP**: Novos estados podem ser adicionados sem modificar existentes
  - **LSP**: Estados podem ser substituídos por subclasses
  - **ISP**: Interface EstadoUsina define apenas métodos essenciais
  - **DIP**: Contexto depende da abstração EstadoUsina, não de implementações concretas

**Regras Implementadas**:
- OPERACAO_NORMAL -> ALERTA_AMARELO: se temperatura > 300C
- ALERTA_AMARELO -> ALERTA_VERMELHO: se temperatura > 400C por mais de 30 segundos
- ALERTA_VERMELHO -> EMERGENCIA: se sistema de resfriamento falhar
- Transições bidirecionais validadas, unidirecionais para escalação de alertas
- Modo MANUTENCAO pode ser ativado de qualquer estado (exceto alertas críticos)

### Questão 4:
**Problema**: Validação de documentos fiscais com múltiplas regras em cadeia.

**Padrão**: Chain of Responsibility Pattern + Circuit Breaker

**Justificativa**:
- Desacopla remetente de receptores (validadores)
- Permite adicionar/remover validadores dinamicamente
- Suporta validações condicionais e rollback
- Princípios SOLID aplicados:
  - **SRP**: Cada validador tem responsabilidade única
  - **OCP**: Novos validadores podem ser adicionados sem modificar existentes
  - **DIP**: Cliente depende de abstração ValidationHandler

## Como Executar

Cada questão possui um arquivo `Demo.java` que demonstra o funcionamento do padrão implementado.

```bash
# Questão 1
cd question1_strategy
javac *.java
java Demo

# Questão 2
cd question2_adapter
javac *.java
java Demo

# Questão 3
cd question3_state
javac *.java
java Demo

# Questão 4
cd question4_chain_of_responsibility
javac *.java
java Demo
```

## Princípios SOLID Aplicados

- **S**ingle Responsibility Principle: Cada classe tem uma única razão para mudar
- **O**pen/Closed Principle: Aberto para extensão, fechado para modificação
- **L**iskov Substitution Principle: Subclasses podem substituir suas classes base
- **I**nterface Segregation Principle: Interfaces específicas ao invés de uma única interface geral
- **D**ependency Inversion Principle: Dependência de abstrações, não de implementações concretas