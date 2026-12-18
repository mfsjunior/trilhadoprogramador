# Trilha 1 — Lógica de Programação com Java

Código de todas as 24 aulas da Trilha 1 do canal. Cada pasta é uma aula, e o tema de todas elas é o mesmo: um **sistema acadêmico** (alunos, notas, médias). Na última aula, tudo vira um projeto completo.

## Como rodar

1. Instale o **JDK 21** (Temurin ou Oracle).
2. Abra a pasta da aula no terminal.
3. Rode o arquivo direto, sem compilar antes:

```bash
java SituacaoAluno.java
```

> Se os acentos aparecerem estranhos no terminal do Windows, rode `chcp 65001` antes.

## O mapa da lógica: tudo é dado

A parte básica segue um caminho só, que vale para qualquer linguagem (muda a sintaxe, não o caminho):

```text
Dados → Operar → Decidir → Repetir → Agrupar → Organizar
```

| Etapa | O que é | Aulas |
| --- | --- | --- |
| 1. Dados | variáveis e tipos | Aulas 03–04 |
| 2. Operar | operadores | Aula 05 |
| 3. Decidir | if, else, switch | Aulas 06–07 |
| 4. Repetir | while, for | Aulas 08–10 |
| 5. Agrupar | vetores, matrizes, strings | Aulas 11–13 |
| 6. Organizar | métodos e recursão | Aulas 14–16 |

## Como trabalhamos (mentalidade de engenheiro)

- **Git desde a aula 2.** Todo desafio é entregue com commit e pull request, como numa empresa.
- **Pedido de cliente.** Os desafios chegam como pedidos (da secretaria, do financeiro, da coordenação), não como enunciados de prova.
- **Critérios de aceite.** Cada pedido tem uma tabela de testes. Você escreve e roda os testes antes de dizer que terminou.
- **Refatoração.** Nas aulas 10, 14, 18 e 24 voltamos a um código antigo para melhorá-lo sem mudar o que ele faz.

## Aulas

| Aula | Tema | Arquivos principais |
| --- | --- | --- |
| 01 | Como um programador pensa: algoritmos e fluxogramas | `MediaAluno.java` |
| 02 | Ambiente: JDK, IDE, Git e o primeiro programa | `OlaMundo.java` |
| 03 | Variáveis e tipos de dados | `Variaveis.java` |
| 04 | Entrada e saída com Scanner | `EntradaSaida.java` |
| 05 | Operadores aritméticos, relacionais e lógicos | `Operadores.java` |
| 06 | Condicionais: if, else e else if | `SituacaoAluno.java` |
| 07 | switch | `Calculadora.java` |
| 08 | while e do-while | `ValidaNota.java`, `MenuDoWhile.java` |
| 09 | for | `LacoFor.java` |
| 10 | Exercícios resolvidos: condicionais e laços | `OrdemCrescente.java`, `DescontoProgressivo.java`, `MediaAteZero.java`, `SituacaoTurma.java` (refatoração) |
| 11 | Vetores | `NotasTurma.java` |
| 12 | Matrizes | `BoletimMatriz.java` |
| 13 | Strings | `Textos.java` |
| 14 | Métodos e parâmetros | `Metodos.java`, `NotasTurmaRefatorado.java` (refatoração) |
| 15 | Escopo e retorno | `Escopo.java` |
| 16 | Recursão | `Recursao.java` |
| 17 | Debugger e erros comuns | `CodigoComBugs.java`, `CodigoCorrigido.java` |
| 18 | try/catch | `LeituraSegura.java`, `CalculadoraSegura.java` (refatoração) |
| 19 | Busca linear e binária | `Busca.java` |
| 20 | Ordenação | `Ordenacao.java` |
| 21 | Complexidade (Big O) | `Complexidade.java` |
| 22 | Programando com IA | `CodigoGeradoPorIA.java`, `CodigoRevisado.java` |
| 23 | Projeto: jogo de adivinhação | `JogoAdivinhacao.java` |
| 24 | Projeto final: sistema de notas | `SistemaNotas.java` |

## Desafios e pull requests

Cada aula termina com um **desafio** (lista em `DESAFIOS.md`). Você envia a sua solução por **pull request** na pasta `solucoes/aulaNN/seu-usuario/`; o passo a passo está em `CONTRIBUTING.md`. As soluções mais interessantes aparecem no **PR da semana**, nos vídeos.

As resoluções de referência ficam na branch `resolucoes` (arquivos `DesafioResolucao` em cada pasta). Só abra quando tiver tentado de verdade.
