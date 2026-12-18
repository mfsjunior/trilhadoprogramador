# Aula 01 — Como um programador pensa

Um algoritmo é uma sequência **finita**, **ordenada** e **sem ambiguidade** de passos que resolve um problema. Quase todo programa segue o ciclo **Entrada → Processamento → Saída**.

```mermaid
flowchart LR
    E["Entrada\n(notas do aluno)"] --> P["Processamento\n(calcular a média)"]
    P --> S["Saída\n(Média: 7.5)"]
```

## Símbolos do fluxograma

| Símbolo | Nome | Uso |
| --- | --- | --- |
| Oval | Terminal | Início e Fim |
| Paralelogramo | Entrada/Saída | Ler nota, Mostrar média |
| Retângulo | Processamento | media = (n1 + n2) / 2 |
| Losango | Decisão | media >= 7? (Sim/Não) |
| Seta | Fluxo | Ordem de execução |

## Exemplo: média de um aluno

```mermaid
flowchart TD
    I(["Início"]) --> E1[/"Ler nota1 e nota2"/]
    E1 --> P1["media = (nota1 + nota2) / 2"]
    P1 --> S1[/"Exibir media"/]
    S1 --> F(["Fim"])
```

O mesmo algoritmo em Java está em `MediaAluno.java`. Rode com:

```bash
java MediaAluno.java
```

## Desafio

Desenhe no caderno o fluxograma de um **verificador de maioridade**: leia a idade e mostre "Maior de idade" se for 18 ou mais, ou "Menor de idade" caso contrário.

Envie sua solução por pull request (veja `CONTRIBUTING.md`). Resolução de referência na branch `resolucoes`.

## O mapa da lógica: tudo é dado

Todo programa guarda dados e trabalha com eles. A parte básica do curso segue este caminho, que vale para qualquer linguagem:

```text
Dados → Operar → Decidir → Repetir → Agrupar → Organizar
```

| Etapa | Java | Python | PHP |
| --- | --- | --- | --- |
| Dados | `int idade = 20;` | `idade = 20` | `$idade = 20;` |
| Operar | `media = (n1 + n2) / 2;` | `media = (n1 + n2) / 2` | `$media = ($n1 + $n2) / 2;` |
| Decidir | `if (media >= 7) { }` | `if media >= 7:` | `if ($media >= 7) { }` |
| Repetir | `for (int i = 0; i < 3; i++)` | `for i in range(3):` | `for ($i = 0; $i < 3; $i++)` |
| Agrupar | `double[] notas = {7, 8};` | `notas = [7, 8]` | `$notas = [7, 8];` |
| Organizar | `static double media(...)` | `def media(notas):` | `function media($notas)` |

Muda a sintaxe, não o caminho.
