# Library Management System

Projeto de estudo de **Backend Java** que começa nos fundamentos de Java/OOP e evolui até uma API Spring Boot com MySQL, segurança, RAG e agentes de IA. O objetivo é aprender a ordem lógica em que um projeto profissional nasce, é organizado e cresce.

## O que o sistema faz
Gerencia **livros**, **membros**, **empréstimos** e **multas** de uma biblioteca. As regras de negócio estão em [`docs/specs/library-domain.md`](docs/specs/library-domain.md) e a trilha completa em [`docs/plans/roadmap.md`](docs/plans/roadmap.md).

## Tecnologias
- **Java 25** e **Maven 3.9.16**
- **Spring Boot** (a partir da Fase 3)
- **MySQL 8.4** (Docker)
- **Docker + VS Code Dev Containers**
- **JUnit 5 + Mockito** (Fase 5)
- **Spring AI / LangChain4j** (Fases 6–8)
- **Git + Conventional Commits**

---

## Como abrir o ambiente (Dev Container)

Pré-requisitos: Docker instalado e VS Code com a extensão **Dev Containers** (`ms-vscode-remote.remote-containers`).

1. Abra a pasta do projeto no VS Code.
2. `Ctrl+Shift+P` → **“Dev Containers: Open Folder in Container...”** (ou “Reopen in Container”).
3. Aguarde o build. O ambiente já sobe com **Java 25**, **Maven**, **MySQL** e **Claude Code**.

### Claude Code dentro do Dev Container

O arquivo [`.devcontainer/devcontainer.json`](.devcontainer/devcontainer.json) declara o feature oficial:

```json
"ghcr.io/anthropics/devcontainer-features/claude-code:1.0": {}
```

Esse feature instala o CLI `claude` globalmente e a extensão **Claude Code** do VS Code dentro do container.

O CLI está configurado para usar a **API compatível da Anthropic (DeepSeek)**, com as variáveis repassadas pelo `docker-compose.yml` a partir do `.env`:

| Variável | Exemplo |
|---|---|
| `ANTHROPIC_BASE_URL` | `https://api.deepseek.com/anthropic` |
| `ANTHROPIC_AUTH_TOKEN` | seu token (nunca versionado) |
| `ANTHROPIC_MODEL` | `deepseek-chat` |

Para usar:

1. Copie o modelo e preencha os valores locais:
   ```bash
   cp .env.example .env
   ```
2. No terminal **dentro do container**, rode:
   ```bash
   claude
   ```

> Com essas variáveis configuradas, **não é necessário fazer o login OAuth da Anthropic**.
> Segurança: o `.env` nunca é versionado. O `.env.example` serve apenas como modelo.

---

## Comandos úteis dentro do Dev Container

### Java e Maven
```bash
java -version          # Java 25
mvn -version           # Maven 3.9.16

mvn compile            # compila o projeto
mvn test               # roda os testes
mvn spring-boot:run    # sobe a API (a partir da Fase 3)
```

### Java puro (Fase 1)
```bash
javac -d out caminho/para/Classe.java
java -cp out nome.do.pacote.Classe
```

### MySQL
O cliente `mysql` fica no container do banco. A partir do terminal do Dev Container:

```bash
docker exec -it library-bootcamp-mysql-1 sh -c \
  'mysql -u "$MYSQL_USER" -p"$MYSQL_PASSWORD" "$MYSQL_DATABASE"'
```

Ou usando o Compose de dentro do container:

```bash
docker compose -p library-bootcamp exec mysql sh -c \
  'mysql -u "$MYSQL_USER" -p"$MYSQL_PASSWORD" "$MYSQL_DATABASE"'
```

Do host (fora do container), o mesmo comando funciona com `docker compose exec mysql ...`.
Se o nome do container mudar, confira com `docker ps`.

### Claude Code
```bash
claude                 # abre o Claude Code dentro do container
```

---

## Estrutura do repositório

| Caminho | Tipo | Responsabilidade |
|---|---|---|
| `.devcontainer/` | **Projeto** (ambiente) | Define o Dev Container: Java 25, Maven, feature do Claude Code e extensões do VS Code. |
| `docker-compose.yml` | **Projeto** (ambiente) | Sobe os serviços `app` (Dev Container) e `mysql`, com volume e healthcheck. |
| `.env.example` | **Projeto** (configuração) | Modelo público das variáveis de ambiente; o `.env` real não é versionado. |
| `CLAUDE.md` | **Projeto** (documento) | Regras do projeto: papel do mentor, pilares, idioma, Git e ambiente. Não é código. |
| `docs/workflows/lesson-workflow.md` | **Projeto** (documento) | Como cada bloco de trabalho funciona. Não é código. |
| `docs/standards/coding-standards.md` | **Projeto** (documento) | Regras que o código deve seguir. Orienta o código, mas não faz parte dele. |
| `docs/specs/library-domain.md` | **Projeto** (documento) | O que o sistema gerencia e as regras de negócio. Não é código. |
| `docs/specs/frontend-integration.md` | **Projeto** (documento) | Requisito futuro de front-end Java + HTML/CSS e CORS (backlog, fora da trilha principal). Não é código. |
| `docs/plans/roadmap.md` | **Projeto** (documento) | Ordem das fases e próximo passo. Não é código. |
| `README.md` | **Projeto** (documento) | Este guia de uso e visão geral. Não é código. |

O código Java começa a aparecer na **Fase 1** (`src/main/java/...`), com os pacotes `domain` e `exception`.

---

## Segredos e arquivos locais
- `.env` — credenciais locais; **nunca versionado**.
- `.env.example` — modelo versionável, com valores de exemplo.
- `prompt-bootcamp-java.md` — documento mestre local do bootcamp; **não versionado**.

## Fluxo de trabalho e Git
- Trabalho em **blocos pequenos**: anunciar → explicar → criar → validar → commitar.
- Commits diretamente na `main` (projeto de estudo, sem branches de tópico nem PRs).
- **Conventional Commits** em inglês: `feat:`, `fix:`, `refactor:`, `test:`, `docs:`, `chore:`.
- O `git push` é feito pelo autor do projeto; o agente nunca executa push.

## Estado atual
- **Fase 0 — Ambiente e estrutura:** concluída.
- **Fase 1 — Java 25 e OOP:** concluída — domínio (`Book`, `Member`, `Loan`, `Fine`), exceções, `Identifiable`, `BookSummary`, `LibraryCatalog` e streams.
- **Fase 2 — Injeção de dependência:** próxima — pacotes `service` e `config` (DI manual antes do Spring).
- **Evoluções futuras:** front-end Java + HTML/CSS e CORS registrados em [`docs/specs/frontend-integration.md`](docs/specs/frontend-integration.md) como backlog.
- **Retomada:** o documento local `docs/plans/current-status.md` (não versionado) traz o ponto exato de continuação.

## Evoluções futuras (backlog)
- **Front-end Java + HTML/CSS em projeto separado (outra origem) e CORS:** especificado em [`docs/specs/frontend-integration.md`](docs/specs/frontend-integration.md). Não altera a ordem das Fases 0–8; será implementado quando entrar no cronograma.
