# Desafios da Trilha 1

Cada desafio é um **pedido de cliente**, como no trabalho de verdade. Antes de codar, responda: qual é a entrada, o processamento e a saída?

Cada pedido vem com **critérios de aceite**: a tabela de cenários e resultados esperados. Seu código só está pronto quando passa em todos. Rode cada cenário antes de abrir o PR.

Envie por pull request em `solucoes/aulaNN/seu-usuario/` (passo a passo em `CONTRIBUTING.md`). As resoluções de referência ficam na branch `resolucoes`.

## Aula 01 · Pedido: Portaria do campus

> A festa de formatura é só para maiores de 18, e a portaria precisa decidir quem entra. Desenhe o fluxograma: lê a idade e mostra “Maior de idade” (18 ou mais) ou “Menor de idade”.

| Cenário | Resultado esperado |
| --- | --- |
| idade 18 | Maior de idade |
| idade 17 | Menor de idade |
| idade 40 | Maior de idade |

**Como testar:** Faça o teste de mesa: percorra o fluxograma com o dedo para cada idade.

## Aula 02 · Pedido: Secretaria acadêmica

> A secretaria quer um cartão de apresentação no terminal para cada aluno novo: nome, curso e cidade, entre duas linhas de “=”. Entregue no seu primeiro pull request.

| Cenário | Resultado esperado |
| --- | --- |
| java CartaoApresentacao.java | Roda sem erro |
| Primeira e última linha | Só sinais de “=” |
| Linhas do meio | Nome, curso e cidade |

**Como testar:** Rode o programa e confira a saída linha por linha.

## Aula 03 · Pedido: Coordenação

> Dois professores trocaram de sala. O sistema guarda a sala de cada um nas variáveis A e B. Troque os valores e mostre antes e depois da troca.

| Cenário | Resultado esperado |
| --- | --- |
| A = 10, B = 25 | Depois: A = 25, B = 10 |
| A = 7, B = 7 | Depois: A = 7, B = 7 |
| A = -3, B = 0 | Depois: A = 0, B = -3 |

**Como testar:** Troque os valores iniciais no código e rode de novo para cada linha.

## Aula 04 · Pedido: Setor de intercâmbio

> Os alunos de intercâmbio vindos dos EUA só entendem Fahrenheit. Leia a temperatura em Celsius e mostre em Fahrenheit (F = C × 1.8 + 32).

| Cenário | Resultado esperado |
| --- | --- |
| 0 | 32.0 °F |
| 100 | 212.0 °F |
| -40 | -40.0 °F |
| 36.5 | 97.7 °F |

**Como testar:** Rode uma vez para cada entrada.

## Aula 05 · Pedido: Financeiro

> O financeiro dá 10% de desconto na mensalidade paga em 3 parcelas e quer saber se o valor final ficou abaixo de R$ 1000.

| Cenário | Resultado esperado |
| --- | --- |
| 1000 | Final R$ 900.00, parcelas de R$ 300.00, abaixo: true |
| 1200 | Final R$ 1080.00, parcelas de R$ 360.00, abaixo: false |
| 1111.12 | Final R$ 1000.01, abaixo: false |

**Como testar:** O último caso pega quem arredonda antes de comparar.

## Aula 06 · Pedido: Calendário acadêmico

> O calendário precisa saber se fevereiro terá 29 dias. Leia um ano e diga se ele é bissexto.

| Cenário | Resultado esperado |
| --- | --- |
| 2024 | é bissexto |
| 2023 | não é bissexto |
| 1900 | não é bissexto |
| 2000 | é bissexto |

**Como testar:** 1900 e 2000 são os casos que derrubam a regra incompleta.

## Aula 07 · Pedido: App de horários

> O app de horários recebe o dia como número (1 = Domingo) e precisa mostrar o nome do dia e se tem aula. Use o switch moderno.

| Cenário | Resultado esperado |
| --- | --- |
| 1 | Domingo, sem aula |
| 4 | Quarta-feira, dia de aula |
| 9 | Dia inválido |

**Como testar:** Sempre teste um valor fora da faixa.

## Aula 08 · Pedido: TI do campus

> A TI quer que o login do portal bloqueie a conta depois de 3 senhas erradas. Use 1234 como senha de teste.

| Cenário | Resultado esperado |
| --- | --- |
| 1234 | Acesso liberado! |
| 1111, depois 1234 | Restam 2, depois Acesso liberado! |
| 1, 2, 3 | Conta bloqueada. |

**Como testar:** Teste o caminho feliz, um erro no meio e o bloqueio.

## Aula 09 · Pedido: Professor de matemática

> O professor de matemática quer a sequência de Fibonacci para usar em aula: mostre os 15 primeiros termos usando for.

| Cenário | Resultado esperado |
| --- | --- |
| Início da saída | 0 1 1 2 3 5 8 |
| 15º termo | 377 |
| Quantidade | 15 números |

**Como testar:** Conte os números da saída: 14 ou 16 é o erro clássico de laço.

## Aula 10 · Pedido: Semana acadêmica

> A oficina da semana acadêmica tem 5 inscritos. A organização precisa saber quantos são maiores de idade e quantos são menores.

| Cenário | Resultado esperado |
| --- | --- |
| 18 17 30 15 22 | 3 maiores, 2 menores |
| 10 11 12 13 14 | 0 maiores, 5 menores |
| 18 18 18 18 18 | 5 maiores, 0 menores |

**Como testar:** O 18 exato confere se você usou >= e não >.

## Aula 11 · Pedido: Laboratório de física

> Um sensor do laboratório manda 10 leituras e valores negativos são erro de leitura. Troque os negativos por zero e diga quantos foram trocados.

| Cenário | Resultado esperado |
| --- | --- |
| 1 -2 3 -4 5 6 7 8 9 -10 | [1, 0, 3, 0, 5, 6, 7, 8, 9, 0], 3 trocados |
| 1 2 3 4 5 6 7 8 9 10 | Nada muda, 0 trocados |
| 0 0 0 0 0 0 0 0 0 0 | Zero não é negativo: 0 trocados |

**Como testar:** Cole cada linha de entrada de uma vez no terminal.

## Aula 12 · Pedido: Professora de álgebra

> A professora de álgebra quer conferir as diagonais das matrizes 3×3 da lista: some a diagonal principal e a secundária.

| Cenário | Resultado esperado |
| --- | --- |
| 1 2 3 / 4 5 6 / 7 8 9 | Principal 15, secundária 15 |
| 2 0 0 / 0 2 0 / 0 0 2 | Principal 6, secundária 2 |
| 1 0 5 / 0 1 0 / 5 0 1 | Principal 3, secundária 11 |

**Como testar:** Troque a matriz no código para cada linha da tabela.

## Aula 13 · Pedido: Biblioteca

> A biblioteca vai fazer um concurso de palíndromos e quer um verificador que ignore espaços e maiúsculas.

| Cenário | Resultado esperado |
| --- | --- |
| Ame a ema | é palíndromo |
| arara | é palíndromo |
| Java | não é palíndromo |

**Como testar:** Teste com frase, com palavra e com um caso negativo.

## Aula 14 · Pedido: Secretaria acadêmica

> A secretaria guarda as faltas da semana num vetor e quer o total e a média. Crie um método de soma e um de média que usa o de soma.

| Cenário | Resultado esperado |
| --- | --- |
| {2, 0, 5, 1, 3} | Total 11, média 2.2 |
| {4} | Total 4, média 4.0 |
| { } (vetor vazio) | Total 0, média 0 (sem erro) |

**Como testar:** O vetor vazio mostra se seu método divide por zero.

## Aula 15 · Pedido: Coordenação

> A coordenação quer saber a média da turma e quantos alunos ficaram acima dela, cada coisa num método separado.

| Cenário | Resultado esperado |
| --- | --- |
| {8.0, 5.5, 9.0, 6.0, 7.5} | Média 7.20, 3 acima |
| {7, 7, 7} | Média 7.00, 0 acima |
| {10, 0} | Média 5.00, 1 acima |

**Como testar:** Quem tira exatamente a média não está acima dela.

## Aula 16 · Pedido: Professor de algoritmos

> O professor de algoritmos quer a potência calculada com recursão, sem usar Math.pow. Dica: qualquer número elevado a zero é 1.

| Cenário | Resultado esperado |
| --- | --- |
| 2 e 10 | 1024 |
| 3 e 4 | 81 |
| 7 e 0 | 1 |

**Como testar:** O expoente 0 testa o seu caso base.

## Aula 17 · Pedido: Suporte ao aluno

> Um aluno reclamou: tirou 7, 8, 6 e 8 e o sistema disse “Reprovado”. Ache os 3 bugs de MediaComBug.java usando o debugger. Proibido achar só olhando.

| Cenário | Resultado esperado |
| --- | --- |
| Notas 7, 8, 6, 8 (hoje) | Média 5.0, Reprovado: errado |
| Notas 7, 8, 6, 8 (corrigido) | Média 7.25, Aprovado |
| Para cada bug | Linha e valor errado que o debugger mostrou |

**Como testar:** No PR, descreva cada bug com a linha e o valor que você viu no debugger.

## Aula 18 · Pedido: Financeiro

> A calculadora que divide o valor entre turmas quebra quando alguém digita letra ou zero. O financeiro quer uma que nunca feche sozinha.

| Cenário | Resultado esperado |
| --- | --- |
| 10 e 4 | Resultado: 2.50 |
| abc, depois 10 e 2 | Valor inválido, depois 5.00 |
| 10, 0, depois 5 | Divisor não pode ser zero, depois 2.00 |

**Como testar:** O programa só passa se nenhum caso terminar com exceção.

## Aula 19 · Pedido: Secretaria acadêmica

> A secretaria quer achar um aluno pelo nome na lista de chamada, sem diferenciar maiúsculas de minúsculas.

| Cenário | Resultado esperado |
| --- | --- |
| Carla | Posição 2 |
| carla | Posição 2 |
| Zeca | Aluno não encontrado |

**Como testar:** Lista: Ana, Bruno, Carla, Diego, Elisa.

## Aula 20 · Pedido: Coordenação

> A coordenação vai premiar os 3 melhores da turma e quer o pódio com nome e nota, do maior para o menor.

| Cenário | Resultado esperado |
| --- | --- |
| Ana 8.2, Bruno 6.5, Carla 9.7, Diego 7.0, Elisa 9.1 | 1º Carla 9.7, 2º Elisa 9.1, 3º Ana 8.2 |
| Nomes junto das notas | Carla continua com 9.7 depois de ordenar |
| Empate (duas notas 9.7) | As duas aparecem no pódio |

**Como testar:** Se o nome e a nota se separarem, o teste do meio falha.

## Aula 21 · Pedido: Equipe de sistemas

> O sistema vai receber 1 milhão de alunos. A equipe quer saber quais trechos de código aguentam: diga o Big O dos 4 trechos de aula21-big-o/Desafio.md.

| Cenário | Resultado esperado |
| --- | --- |
| n dobra, operações dobram | O(n) |
| n dobra, operações quadruplicam | O(n²) |
| n dobra, operações quase não mudam | O(1) ou O(log n) |

**Como testar:** Prove sua resposta: conte as operações com n = 1.000 e n = 2.000.

## Aula 22 · Pedido: Coordenação

> A coordenação quer usar IA para gerar código. Antes de confiar, peça a uma IA a solução de “contar vogais” e teste. Escreva os casos ANTES de rodar.

| Cenário | Resultado esperado |
| --- | --- |
| Java | 2 |
| ação está ótima | 8 (acentos contam) |
| texto vazio | 0 |

**Como testar:** Se a IA errar algum caso, conte no PR qual foi e por quê.

## Aula 23 · Pedido: Feira de profissões

> O estande do curso na feira de profissões quer um jogo: o visitante pensa num número de 1 a 100 e o computador adivinha com busca binária.

| Cenário | Resultado esperado |
| --- | --- |
| Visitante pensa em 50 | Acerta na 1ª tentativa |
| Visitante pensa em 100 | Acerta em 7 tentativas |
| Visitante pensa em 1 | Acerta em 6 tentativas |

**Como testar:** Se passar de 7 tentativas, a busca não está dividindo ao meio.

## Aula 24 · Pedido: Coordenação

> A coordenação quer frequência no sistema de notas: abaixo de 75%, a situação vira “Reprovado por falta”, mesmo com nota alta. Publique no GitHub e envie por PR.

| Cenário | Resultado esperado |
| --- | --- |
| Nota 9.0, frequência 70% | Reprovado por falta |
| Nota 9.0, frequência 75% | Aprovado (75% exato passa) |
| Nota 4.0, frequência 100% | Reprovado (pela nota) |

**Como testar:** Escreva esses testes no README do seu PR antes de mexer no código.
