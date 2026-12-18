# Aula 22 — Programando com IA sem parar de aprender

A IA é ótima professora particular e péssima "cola". A regra desta trilha: **você tem que conseguir explicar cada linha do código que entregar**.

## Três jeitos de usar IA (do melhor para o pior enquanto você aprende)

| Uso | Exemplo de prompt | Quando usar |
| --- | --- | --- |
| Tutor | "Me explique o que é busca binária com um exemplo de 5 números. Não escreva o código." | Sempre que um conceito não entrou |
| Revisor | "Aqui está meu código. Aponte erros e me dê dicas, mas não reescreva." | Depois de você tentar sozinho |
| Gerador | "Escreva um método que ordene um vetor." | Só quando você já sabe fazer e quer ganhar tempo |

## Prompt modelo para estudar

```text
Sou iniciante em Java e estou estudando [TEMA].
1. Explique o conceito em até 5 linhas, com um exemplo do dia a dia.
2. Me passe 3 exercícios, do mais fácil para o mais difícil.
3. NÃO mostre as respostas. Quando eu enviar minha solução, revise e
   diga o que melhorar, sem reescrever o código inteiro.
```

## Revisando código gerado por IA

`CodigoGeradoPorIA.java` parece certo e compila, mas tem 2 erros. `CodigoRevisado.java` mostra a versão corrigida. Checklist para revisar qualquer código que você não escreveu:

1. Rode com casos normais **e** casos extremos (vetor vazio, zero, número negativo).
2. Confira as divisões: inteira ou decimal?
3. Confira os limites dos laços: `<` ou `<=`? Começa em 0 ou em 1?
4. Leia cada linha e explique em voz alta o que ela faz.

## Desafio

Peça a uma IA a solução do exercício "contar vogais de uma frase". Antes de rodar, escreva 3 casos de teste (entrada e saída esperada), incluindo um caso com letras maiúsculas e acentos. Rode e veja se a IA acertou todos.

Envie seus casos de teste e o resultado por pull request. Resolução comentada na branch `resolucoes`.
