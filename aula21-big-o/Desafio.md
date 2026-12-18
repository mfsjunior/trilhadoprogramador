# Desafio da aula 21 — Qual é a complexidade?

Diga o Big O de cada trecho, sendo `n` o tamanho do vetor `v`. Envie a resposta num arquivo `Respostas.md` na sua pasta de soluções, com uma linha de justificativa para cada trecho.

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
