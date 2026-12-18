# Como publicar este repositório no GitHub (para o professor)

Estes comandos criam a branch `main` **sem** as resoluções e a branch `resolucoes` **com** elas. Assim os alunos não veem as respostas no histórico da `main`. Rode uma vez só, dentro desta pasta, no Git Bash ou no PowerShell.

1. Crie um repositório **vazio** no GitHub chamado `trilhadoprogramador` (sem README).
2. Rode:

```bash
git init -b main
git add .
git reset -q -- "aula*/DesafioResolucao.*"
git commit -m "Trilha 1: aulas, desafios e guia de contribuição"

git checkout -b resolucoes
git add "aula*/DesafioResolucao.*"
git commit -m "Resoluções de referência dos desafios"

git checkout main
git remote add origin https://github.com/SEU-USUARIO/trilhadoprogramador.git
git push -u origin main resolucoes
```

3. No GitHub, em **Settings → Branches**, deixe a `main` como branch padrão e ative a proteção para exigir pull request (assim ninguém altera a `main` direto).

Depois de publicar, pode apagar este arquivo.
