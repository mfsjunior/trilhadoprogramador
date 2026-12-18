# Aula 24 — Projeto final: Sistema de Notas de Alunos

Programa de terminal que fecha a Trilha 1 usando tudo o que vimos.

```bash
java SistemaNotas.java
```

## Funcionalidades

| Opção | O que faz | Conteúdo da trilha usado |
| --- | --- | --- |
| 1 | Cadastrar aluno (sem nome repetido) | Vetores, Strings, busca linear |
| 2 | Lançar as 3 notas (só aceita de 0 a 10) | Matriz, try/catch, while de validação |
| 3 | Relatório da turma em tabela | Laços aninhados, printf |
| 4 | Buscar aluno por parte do nome | `contains`, `toLowerCase` |
| 5 | Ranking pela média | Selection sort |
| 6 | Estatísticas: média geral, maior, menor, % de aprovação | Acumuladores, switch |

## Roteiro de teste para mostrar no vídeo

```text
1 → Ana          2 → Ana   → 8, 9, 7.5
1 → Bruno        2 → Bruno → 5, 6, abc (erro tratado), 4
1 → Carla        2 → Carla → 10, 9.5, 11 (fora do intervalo), 9
3 (relatório)  5 (ranking)  6 (estatísticas)  4 → "an"  0
```

## Desafio final (aberto)

Adicione a **frequência** de cada aluno: leia o total de aulas e as presenças e, se a frequência for menor que 75%, a situação passa a ser "Reprovado por falta", independentemente da média. Poste sua solução no GitHub e mande o link nos comentários do vídeo.
