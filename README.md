# ByteBank: Padrões de Projeto em Java

Projeto em **Java puro**, sem dependências, que simula operações de um banco digital usando cinco padrões de projeto (Design Patterns).

## Padrões aplicados

| Padrão | Onde | Para que serve aqui |
|---|---|---|
| **Singleton** | `singleton/Banco` | Garante um único repositório de contas na aplicação. |
| **Strategy** | `strategy/TarifaSaque` e implementações | Cada tipo de conta calcula a tarifa de saque de um jeito: corrente (fixa de 2), universitária (zero) e empresarial (1%, mínimo 1). |
| **Chain of Responsibility** | `chain/Validador` e implementações | As validações (tipo, valor e saldo) formam uma corrente. Cada elo verifica uma regra e passa a operação adiante. |
| **Observer** | `observer/OperacaoListener` e implementações | Depois de cada operação bem-sucedida, os ouvintes são avisados: um envia "SMS" e outro guarda a auditoria. |
| **Facade** | `facade/BancoFacade` | Oferece uma interface simples (`abrirConta`, `executar`) que esconde todos os outros padrões. |

## Fluxo de uma operação

```
Main -> BancoFacade.executar()
          |-> Banco (Singleton) busca a conta
          |-> Validador (Chain): Tipo -> Valor -> Saldo
          |-> Conta.depositar/sacar, com a tarifa vinda da Strategy
          |-> OperacaoListener (Observer): SMS + Auditoria
```

Erros de negócio são representados pela exceção `OperacaoInvalidaException`. A fachada transforma essa exceção em uma mensagem `ERRO: ...`.

## Estrutura

```
src/br/com/bytebank/
├── Main.java
├── chain/        Validador, ValidadorTipo, ValidadorValor, ValidadorSaldo
├── exception/    OperacaoInvalidaException
├── facade/       BancoFacade
├── model/        Conta, Operacao
├── observer/     OperacaoListener, NotificacaoSms, Auditoria
├── singleton/    Banco
└── strategy/     TarifaSaque, TarifaContaCorrente, TarifaContaUniversitaria, TarifaContaEmpresarial
```

## Como executar

Requer o JDK 8 ou superior. Na pasta do projeto, rode:

```bash
javac -d out $(find src -name "*.java")
java -cp out br.com.bytebank.Main
```

Outra opção é abrir a pasta no IntelliJ, Eclipse ou VS Code e executar a classe `Main`.

## Saída esperada

```
> Ana DEPOSITO 50
  [SMS] Ana: DEPOSITO de 50 realizado. Saldo atual: 150
  OK - saldo de Ana: 150
> Ana SAQUE 30
  [SMS] Ana: SAQUE de 30 realizado. Saldo atual: 118
  OK - saldo de Ana: 118
> Bruno SAQUE 50
  [SMS] Bruno: SAQUE de 50 realizado. Saldo atual: 0
  OK - saldo de Bruno: 0
> Bruno SAQUE 1
  ERRO: saldo insuficiente
> Carla SAQUE 500
  [SMS] Carla: SAQUE de 500 realizado. Saldo atual: 495
  OK - saldo de Carla: 495
> Ana PIX 10
  ERRO: operacao invalida
> Ana DEPOSITO 0
  ERRO: valor invalido
> Diego DEPOSITO 10
  ERRO: conta nao encontrada: Diego

=== Auditoria (4 operacoes) ===
Ana | DEPOSITO | 50
Ana | SAQUE | 30
Bruno | SAQUE | 50
Carla | SAQUE | 500
```

## Como evoluir

- Adicionar uma operação de **transferência** entre contas.
- Criar um novo tipo de conta com outra `TarifaSaque`, sem alterar o resto do código.
- Adicionar um novo elo na corrente, como um limite diário de saque.
- Escrever testes com JUnit.
