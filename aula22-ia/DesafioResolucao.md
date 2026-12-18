# Resolução comentada do desafio da aula 22

## Casos de teste escritos ANTES de rodar

| Entrada | Saída esperada | O que testa |
| --- | --- | --- |
| `programar` | 3 | Caso normal |
| `JAVA E LEGAL` | 5 | Letras maiúsculas |
| `ação está ótima` | 8 | Letras acentuadas (ã, á, ó contam como vogal) |

## O que costuma acontecer

A maioria das respostas de IA compara só `a, e, i, o, u` minúsculas. Então:

- o caso 1 passa;
- o caso 2 passa só se a IA usou `toLowerCase()`;
- o caso 3 quase sempre falha, porque `ã`, `á` e `ó` não são `a` nem `o`.

## Uma solução que passa nos três

```java
static int contarVogais(String frase) {
    String vogais = "aeiouáàâãéêíóôõú";
    int total = 0;
    for (char c : frase.toLowerCase().toCharArray()) {
        if (vogais.indexOf(c) >= 0) total++;
    }
    return total;
}
```

A lição: a IA resolve o caso comum; quem pensa nos casos extremos é você.
