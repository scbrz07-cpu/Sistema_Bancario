# 🏦 Sistema Bancário (Java POO)

Aplicação de console desenvolvida em **Java** que simula as operações essenciais de um banco [0.1.1]. O projeto foi criado para consolidar os pilares da **Programação Orientada a Objetos (POO)**, composição entre classes e gerenciamento dinâmico de contas em memória com `ArrayList` [0.1.1].

---

## 🚀 Funcionalidades

- **Abertura de Contas:** Cadastro de clientes (`nome`, `telefone` e `CPF`) vinculados a uma **Conta Corrente** ou **Conta Poupança** [0.1.1].
- **Depósitos:** Adição de saldo mediante validação de valores positivos e busca pelo número da conta [0.1.1].
- **Saques com Regras Específicas:**
  - **Conta Corrente:** Aplica automaticamente uma taxa de operação de **R\$ 2,50** por saque [0.1.1].
  - **Conta Poupança:** Realiza saques sem taxa adicional e conta com suporte a rendimento de **1%** (`aplicarRendimento()`) [0.1.1].
- **Transferência entre Contas:** Valida existência das contas de origem e destino, impede transferências para a mesma conta e debita/credita os valores com segurança [0.1.1].
- **Consulta de Extratos:** Lista todas as contas cadastradas exibindo o tipo de conta, número, dados do titular e saldo atualizado [0.1.1].

---

## 🧠 Conceitos de POO Aplicados

- **Abstração:** A classe `contaBancaria` serve como modelo base abstrato, definindo a estrutura comum e o contrato `sacar(double valor)` [0.1.1].
- **Herança e Polimorfismo:** `contaCorrente` e `contaPoupanca` estendem `contaBancaria`, sobrescrevendo (`@Override`) as regras de saque e convivendo dentro da mesma lista `ArrayList<contaBancaria>` [0.1.1].
- **Composição:** Cada objeto `contaBancaria` possui uma instância da classe `Cliente` como titular [0.1.1].
- **Encapsulamento:** Uso de modificadores `private` e `protected` para proteger dados sensíveis como saldo, CPF e taxas [0.1.1].
- **Tratamento Seguro de Referências (`null`):** Verificações antes de operar contas buscadas na lista para evitar falhas de execução (`NullPointerException`) [0.1.1].

---

## 📂 Estrutura do Projeto

```text
src/
 └── orientacao1/
      └── Sistema_Bancario.java   # Contém as classes Cliente, contaBancaria, contaCorrente, contaPoupanca e o menu principal (main) [0.1.1]
