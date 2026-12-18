# Como enviar a sua solução dos desafios

Toda aula termina com um desafio (lista em `DESAFIOS.md`). Você resolve e envia por **pull request (PR)**. As soluções mais interessantes aparecem no **PR da semana**, no começo das próximas aulas.

## Passo a passo

1. Clique em **Fork** no topo desta página, para ter uma cópia do repositório na sua conta.
2. Clone o seu fork:
   ```bash
   git clone https://github.com/SEU-USUARIO/trilha1-logica-java.git
   cd trilha1-logica-java
   ```
3. Crie uma branch para o desafio:
   ```bash
   git checkout -b desafio-aula06
   ```
4. Coloque a sua solução **somente** nesta pasta:
   ```text
   solucoes/aula06/SEU-USUARIO/
   ```
   Exemplo: `solucoes/aula06/maria-dev/AnoBissexto.java`
5. Faça o commit e envie:
   ```bash
   git add solucoes/aula06/SEU-USUARIO
   git commit -m "Aula 06: desafio do ano bissexto"
   git push origin desafio-aula06
   ```
6. No GitHub, abra o PR do seu fork para este repositório com o título **`Aula 06 - seu-usuario`** e preencha o modelo.

## Regras

- Um PR por desafio, mexendo só na sua pasta dentro de `solucoes/`.
- O código precisa compilar (`java SeuArquivo.java`).
- Explique sua ideia em 2 ou 3 linhas na descrição do PR. Não precisa estar perfeito: errar faz parte.
- Pode revisar o PR dos colegas com comentários gentis e específicos.
- Antes de enviar, não olhe a resolução. Ela fica na branch `resolucoes`, para quando você travar de vez.

## Ver a resolução

```bash
git fetch origin
git checkout resolucoes
```
