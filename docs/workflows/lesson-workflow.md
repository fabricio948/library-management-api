# Lesson Workflow — como cada bloco do bootcamp funciona

## Objetivo
Garantir que o projeto cresça em **blocos pequenos e validados**, na ordem em que um projeto profissional nasce, sem antecipar conceitos ou camadas.

## Ciclo de cada bloco
1. **Anúncio** — o mentor diz o que será criado e por quê.
2. **Conceito** — explicação em português do conceito antes do código.
3. **Criação** — somente os arquivos daquele bloco, com nomes em inglês.
4. **Validação** — o aluno revisa, testa, tira dúvidas e pede ajustes.
5. **Commit** — após a aprovação, `git add` + `git commit` com Conventional Commit em inglês.
6. **Próximo bloco** — só então o ciclo recomeça.

## Regras
- Nunca criar vários arquivos grandes de uma vez.
- Nunca criar pastas/camadas de fases futuras (`controller`, `repository`, etc.) antes da hora.
- Avisar sempre que o aluno precisar fazer algo manual no container ("Reopen in Container") ou rodar um comando.
- Explicações e comentários em **português**; pastas, arquivos, classes, métodos, variáveis, DTOs, endpoints, branches e commits em **inglês**.
- O aluno faz o `git push`; o mentor nunca executa push nem comandos destrutivos.

## Validação no Dev Container
```bash
java -version          # Java 25
mvn -version           # Maven 3.9.16
mvn compile            # compila
mvn test               # executa os testes
mvn spring-boot:run    # sobe a API (a partir da Fase 3)
claude                 # abre o Claude Code dentro do container
```

Consulta ao MySQL a partir do container:
```bash
docker exec -it library-bootcamp-mysql-1 sh -c \
  'mysql -u "$MYSQL_USER" -p"$MYSQL_PASSWORD" "$MYSQL_DATABASE"'
```

## Git
- Commits diretamente na `main` (projeto de estudo, sem branches por tópico).
- Commits em inglês: `feat:`, `fix:`, `refactor:`, `test:`, `docs:`, `chore:`.
- Antes de commitar: mostrar `git status`/`git diff` e traduzir a mensagem.
- Nunca versionar `.env`, senhas, chaves ou o `prompt-bootcamp-java.md`.

## Responsabilidade deste documento
**Tipo:** documento do projeto — **não é código** e não é executado.
**Para que serve:** explicar, para qualquer pessoa, **como o trabalho acontece** neste projeto: a ordem dos blocos, quando parar para validar e como commitar. Consulte este arquivo para entender o processo, não para rodar o sistema.
