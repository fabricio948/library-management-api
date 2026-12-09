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
  - Último commit de código: `fb0fcce` (`refactor: replace generic exceptions with domain exceptions`).

## Próximo bloco — 1.7: interfaces e polimorfismo (proposta)
Objetivo: entender contratos em Java puro antes de chegar ao Spring.
- Discutir onde uma interface reduz o acoplamento no domínio.
- Implementar uma interface pequena e uma segunda implementação, demonstrando polimorfismo na demo.
- Compilar, rodar a demo e validar.
- Commit sugerido: `feat: introduce domain interfaces and polymorphism`.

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
   Leia CLAUDE.md e docs/plans/current-status.md e continue do Bloco 1.7.
   ```
4. Alternativa: continuar na sessão do host; os arquivos são bind mount.

## Estado do Git
- Branch de trabalho: `study/domain-exceptions`.
- Remoto: `origin` → https://github.com/fabricio948/library-management-api.git.
- Commits locais do bloco: `fb0fcce` (refactor) + o commit de atualização deste status (`docs:`). `origin/main`: `dc6408e`.
- A branch ainda não foi enviada — o aluno faz o `git push`.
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
