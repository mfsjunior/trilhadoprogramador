# Resolução do desafio da aula 01 — Verificador de maioridade

```mermaid
flowchart TD
    I(["Início"]) --> E1[/"Ler idade"/]
    E1 --> D1{"idade >= 18?"}
    D1 -- "Sim" --> S1[/"Exibir: Maior de idade"/]
    D1 -- "Não" --> S2[/"Exibir: Menor de idade"/]
    S1 --> F(["Fim"])
    S2 --> F
```

Pontos de atenção:

- O losango sempre tem as duas saídas rotuladas (Sim e Não).
- Os dois caminhos chegam ao mesmo Fim.
- Em Java, esse losango vira um `if/else` (aula 06).
