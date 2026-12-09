# Current Status — retomada do projeto

> Atualizado em 2026-12-09. Este é o ponto de retomada: ele diz onde o projeto parou, o que já está pronto e qual é o próximo bloco.

## Onde estamos
- **Fase 0 — Ambiente e estrutura:** concluída.
- **Fase 1 — Java 25 e OOP:** em andamento.
  - Concluído:
    - Projeto Maven Java 25 (`pom.xml`, `maven-compiler-plugin 3.16.0`).
    - Pacote `domain`: `Book`, `Member`/`MemberStatus`, `Loan`/`LoanStatus`, `Fine`/`FineStatus`.
    - IDs migrados para `UUID` (`UUID.randomUUID()`).
    - Pacote `exception`: `DomainException` + 6 exceções específicas; `Book`, `Loan` e `Fine` lançam exceções de domínio.
    - Demo executável em `LibraryApplication`, incluindo a captura das 6 exceções.
    - Interface `Identifiable` (`UUID getId()`) implementada por `Book`, `Member`, `Loan` e `Fine`; demo de polimorfismo.
  - Último commit de código: `5f2e48c` (`refactor: introduce Identifiable contract for domain entities`).

## Próximo bloco — 1.8: `records` (proposta)
Objetivo: criar tipos imutáveis e concisos para visões de dados.
- Criar um `record` de resumo (ex.: `BookSummary`) com validação no construtor compacto e uma fábrica `from(Book)`.
- Demonstrar na demo que o record é um **snapshot**: não muda quando o `Book` muda.
- Atualizar a especificação do domínio.
- Compilar, rodar a demo e validar.
- Commit sugerido: `feat: add immutable book summary record`.

## Como retomar
1. Abrir o projeto no Dev Container (`Ctrl+Shift+P` → **“Dev Containers: Open Folder in Container...”**).
2. No terminal do container:
   ```bash
   cd /workspace
   mvn -q compile
   java -cp target/classes com.library.management.LibraryApplication
   ```
3. Iniciar o Claude no container com:
   ```
   Leia CLAUDE.md e docs/plans/current-status.md e continue do Bloco 1.8.
   ```
4. Alternativa: continuar na sessão do host; os arquivos são bind mount.

## Estado do Git
- Branch de trabalho: `study/interfaces-polymorphism`.
- Remoto: `origin` → https://github.com/fabricio948/library-management-api.git.
- Commits locais: Bloco 1.6 em `study/domain-exceptions` (`fb0fcce` + docs) e Bloco 1.7 em `study/interfaces-polymorphism` (`5f2e48c` + este docs). `origin/main`: `dc6408e`.
- As branches ainda não foram enviadas — o aluno faz o `git push`.
- `.env` e `prompt-bootcamp-java.md` são locais e ignorados.

## Lembretes
- Fluxo: anunciar → explicar → criar → validar → commitar.
- Commit em inglês ao final de cada bloco aprovado; **sem `git push` pelo agente**.
- UUID já implementado; não voltar para `Long`.
- Front-end separado + CORS é **backlog** (`docs/specs/frontend-integration.md`), fora das Fases 0–8.
- Ainda na Fase 1: `records`, coleções e streams, em Java puro.

## Responsabilidade deste documento
**Tipo:** documento do projeto — **não é código** e não é executado.
**Para que serve:** permitir retomar o projeto em uma nova sessão sem perder o contexto, o foco ou o cronograma.
