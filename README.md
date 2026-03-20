# 🎯 Objetivo do Projeto

Este projeto foi criado para:
* Estudo de Clean Code
* Aprendizado de Design de Software
* Compreensão prática de SOLID
* Apoio para entrevistas técnicas

# 🛠 Tecnologias

* Java
* Programação Orientada a Objetos

# SOLID Examples - Java

Este projeto contém exemplos práticos dos **princípios SOLID** aplicados em Java.  
O objetivo é demonstrar **problemas comuns de design** e como resolvê-los aplicando boas práticas de arquitetura e orientação a objetos.

Cada princípio possui duas implementações:

- **problema** → exemplo que viola o princípio
- **solucao** → refatoração aplicando corretamente o princípio

---

# 📚 Princípios SOLID

SOLID é um conjunto de 5 princípios de design de software que ajudam a criar sistemas mais:

- Manuteníveis
- Escaláveis
- Testáveis
- Flexíveis

Os princípios são:

| Princípio | Nome | Descrição |
|------|------|------|
| SRP | Single Responsibility Principle | Uma classe deve ter apenas uma responsabilidade |
| OCP | Open Closed Principle | Classes devem estar abertas para extensão e fechadas para modificação |
| LSP | Liskov Substitution Principle | Subclasses devem poder substituir suas classes base |
| ISP | Interface Segregation Principle | Interfaces devem ser específicas e não genéricas demais |
| DIP | Dependency Inversion Principle | Depender de abstrações e não de implementações |

---

# 📂 Estrutura do Projeto
src/
├── SRP/
│ ├── problema/
│ └── solucao/
│
├── OCP/
│ ├── problema/
│ └── solucao/
│
├── LSP/
│ ├── problema/
│ └── solucao/
│
├── ISP/
│ ├── problema/
│ └── solucao/
│
└── DIP/
├── problema/
└── solucao/


Cada pasta demonstra um princípio diferente.

---

# 💳 Domínio do Exemplo

O projeto utiliza um **sistema fictício de pagamentos** com métodos como:

- PIX
- TED
- Boleto
- Parcelamento

Esse domínio foi escolhido porque permite demonstrar facilmente problemas comuns de design em sistemas reais.

---

# 🧠 Exemplos

## SRP — Single Responsibility Principle

### Problema
Uma única classe é responsável por:

- validar pagamento
- salvar pagamento
- enviar notificação

Isso cria **alto acoplamento**.

### Solução
As responsabilidades são separadas em:

- `PaymentValidator`
- `PaymentRepository`
- `PaymentNotification`
- `PaymentService`

---

## OCP — Open Closed Principle

### Problema
A classe `PaymentService` usa `if/else` para cada tipo de pagamento.

Adicionar um novo tipo exige **modificar código existente**.

### Solução
Criar implementações específicas:

- `PaymentPixService`
- `PaymentBoletoService`
- `PaymentTedService`

Assim novos tipos podem ser adicionados **sem modificar o código existente**.

---

## LSP — Liskov Substitution Principle

### Problema
Uma subclasse altera o comportamento esperado da classe base, quebrando a substituição.

### Solução
As abstrações são reorganizadas para garantir que qualquer implementação possa substituir a classe base sem quebrar o sistema.

---

## ISP — Interface Segregation Principle

### Problema
Interfaces muito grandes obrigam classes a implementarem métodos que **não utilizam**.

### Solução
Interfaces menores e mais específicas são criadas.

---

## DIP — Dependency Inversion Principle

### Problema
Classes de alto nível dependem diretamente de implementações concretas.

### Solução
As dependências passam a ser feitas através de **interfaces/abstrações**, permitindo maior flexibilidade e desacoplamento.

---

# 🚀 Como Executar

1. Clone o repositório

```bash
git clone <repo>

