# Desafio da aula 21 — Qual é a complexidade?

## Enunciado

Diga o Big O de cada trecho, sendo `n` o tamanho do vetor `v`.

```java
// Trecho A
int primeira = v[0];

// Trecho B
int soma = 0;
for (int i = 0; i < v.length; i++) soma += v[i];

// Trecho C
for (int i = 0; i < v.length; i++)
    for (int j = 0; j < v.length; j++)
        if (v[i] == v[j] && i != j) System.out.println("repetido");

// Trecho D
for (int i = 1; i < v.length; i = i * 2) System.out.println(v[i]);
```

## Resolução

| Trecho | Complexidade | Por quê |
| --- | --- | --- |
| A | O(1) | Um único acesso, não importa o tamanho do vetor |
| B | O(n) | Uma volta para cada elemento |
| C | O(n²) | Para cada elemento, percorre o vetor inteiro de novo |
| D | O(log n) | O `i` dobra a cada volta: 1, 2, 4, 8... chega ao fim em log₂(n) voltas |

Dica para a prova e para entrevista: laço simples costuma ser O(n), laço dentro de laço costuma ser O(n²), e "corta pela metade" ou "dobra" costuma ser O(log n).
