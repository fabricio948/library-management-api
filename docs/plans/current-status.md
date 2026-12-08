# Current Status — retomada do projeto

> Atualizado em 2026-12-08. Este é o ponto de retomada: ele diz onde o projeto parou, o que já está pronto e qual é o próximo bloco.

## Onde estamos
- **Fase 0 — Ambiente e estrutura:** concluída.
- **Fase 1 — Java 25 e OOP:** em andamento.
  - Concluído:
    - Projeto Maven Java 25 (`pom.xml`, `maven-compiler-plugin 3.16.0`).
    - Pacote `domain`: `Book`, `Member`/`MemberStatus`, `Loan`/`LoanStatus`, `Fine`/`FineStatus`.
    - IDs migrados para `UUID` (`UUID.randomUUID()`).
    - Demo executável em `LibraryApplication`.
  - Último commit: `b7b56dd` (sincronizado com `origin/main`).

## Próximo bloco — 1.6: pacote `exception`
Objetivo: substituir exceções genéricas por exceções de domínio.
- Criar `com.library.management.exception`:
  - `DomainException` (base, `RuntimeException`).
  - `MemberInactiveException`.
  - `BookNotAvailableException`.
  - `LoanAlreadyReturnedException` (avaliar outras durante o bloco).
- Ajustar `Book`, `Member`, `Loan` e `Fine` para lançar essas exceções.
- Atualizar `docs/specs/library-domain.md` se necessário.
- Compilar, rodar a demo e validar.
- Commit sugerido: `refactor: replace generic exceptions with domain exceptions`.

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
   Leia CLAUDE.md e docs/plans/current-status.md e continue do Bloco 1.6.
   ```
4. Alternativa: continuar na sessão do host; os arquivos são bind mount.

## Estado do Git
- Branch: `main`.
- Remoto: `origin` → https://github.com/fabricio948/library-management-api.git.
- `HEAD` e `origin/main`: `b7b56dd` (sincronizados).
- `.env` e `prompt-bootcamp-java.md` são locais e ignorados.

## Lembretes
- Fluxo: anunciar → explicar → criar → validar → commitar.
- Commit em inglês ao final de cada bloco aprovado; **sem `git push` pelo agente**.
- UUID já implementado; não voltar para `Long`.
- Front-end separado + CORS é **backlog** (`docs/specs/frontend-integration.md`), fora das Fases 0–8.
- Ainda na Fase 1: interfaces/polimorfismo, `records`, coleções e streams, em Java puro.

## Responsabilidade deste documento
**Tipo:** documento do projeto — **não é código** e não é executado.
**Para que serve:** permitir retomar o projeto em uma nova sessão sem perder o contexto, o foco ou o cronograma.
