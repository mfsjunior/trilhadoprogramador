# Aula 02 — Ambiente: JDK, IDE, Git e o primeiro programa

## O que instalar

1. **JDK 21** (Temurin: adoptium.net). Confira no terminal:
   ```bash
   java -version
   ```
2. **IDE**: IntelliJ IDEA Community ou VS Code com o "Extension Pack for Java".
3. **Git** (git-scm.com) e uma conta no **GitHub**. Confira no terminal:
   ```bash
   git --version
   ```

## Rodando o primeiro programa

```bash
java OlaMundo.java
```

Desde o Java 11 dá para rodar um arquivo direto. O jeito clássico, em dois passos, também funciona:

```bash
javac OlaMundo.java   # compila e gera OlaMundo.class
java OlaMundo         # executa
```

## Anatomia do programa

- `public class OlaMundo` — o nome da classe é igual ao nome do arquivo.
- `public static void main(String[] args)` — o ponto de partida do programa.
- `System.out.println(...)` — mostra um texto e pula linha.
- Toda instrução termina com `;`.

## Git e GitHub: entregando como numa empresa

A partir de hoje, todo desafio é entregue por **pull request**. Três ideias:

- **Repositório**: a pasta do projeto com todo o histórico de mudanças.
- **Commit**: uma foto do código com uma mensagem dizendo o que mudou.
- **Pull request (PR)**: o pedido para o seu código entrar no projeto de outra pessoa.

Configuração (uma vez só):

```bash
git config --global user.name "Seu Nome"
git config --global user.email "seu-email@exemplo.com"
```

Do fork ao pull request:

```bash
# 1. No GitHub, clique em Fork neste repositório. Depois:
git clone https://github.com/SEU-USUARIO/trilha1-logica-java.git
cd trilha1-logica-java

# 2. Uma branch por desafio
git checkout -b desafio-aula02

# 3. Crie solucoes/aula02/SEU-USUARIO/CartaoApresentacao.java e então:
git add solucoes/aula02/SEU-USUARIO
git commit -m "Aula 02: cartão de apresentação"
git push origin desafio-aula02

# 4. No GitHub, abra o PR com o título "Aula 02 - seu-usuario"
```

Detalhes e regras em `CONTRIBUTING.md`.

## Desafio

**Pedido da secretaria acadêmica:** um cartão de apresentação no terminal para cada aluno novo, com nome, curso e cidade, entre duas linhas de `=`. Critérios de aceite em `DESAFIOS.md`. Este é o seu primeiro pull request.

Envie sua solução por pull request (veja `CONTRIBUTING.md`). Resolução de referência na branch `resolucoes`.
