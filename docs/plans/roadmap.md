# Roadmap — trilha de evolução do projeto

Cada fase só começa após a validação da anterior. O projeto evolui de Java puro até agentes de IA.

## Fase 0 — Ambiente e estrutura
- Dev Container (Java 25 + Maven + MySQL).
- `CLAUDE.md`, `.gitignore` e `docs/`.
- Git inicializado, branch de estudo e commits da construção.
- **Concluída quando:** container sobe, versões conferem, MySQL responde e a documentação base está aprovada.

## Fase 1 — Java 25 e OOP na prática
- Pacotes `domain` e `exception` em Java puro.
- `Book`, `Member`, `Loan`, `Fine`, com `BigDecimal`.
- Encapsulamento, interfaces, polimorfismo, composição, `records`, coleções, streams e exceções.
- **Concluída quando:** as regras do domínio rodam e são demonstráveis sem Spring.

## Fase 2 — Injeção de dependência
- Pacotes `service` e `config`.
- Primeiro DI manual por construtor (`new`); depois beans do Spring.
- **Concluída quando:** os serviços funcionam com dependências injetadas e testáveis.

## Fase 3 — Spring Boot e API REST
- Pacotes `controller`, `dto`, `mapper` e handler global de exceções.
- CRUD completo em memória com validações e análise de logs.
- Testes dos endpoints no Bruno.
- **Concluída quando:** todos os endpoints respondem com verbos/status corretos no Bruno.

## Fase 4 — Banco de dados e persistência
- Pacote `repository`, entidades JPA, relacionamentos e `@Transactional`.
- MySQL no Docker, migrations com Flyway e análise do SQL nos logs.
- **Concluída quando:** os dados persistem no MySQL e as migrations rodam do zero.

## Fase 5 — Testes e segurança
- Pacote `test` com JUnit 5 + Mockito.
- Pacote `security`: Spring Security, BCrypt e autenticação JWT.
- **Concluída quando:** testes passam e rotas protegidas exigem token válido.

## Fase 6 — Fundamentos de IA no Java
- Pacote `ai` com Spring AI e exploração de LangChain4j.
- Prompts, tokens, embeddings e saída estruturada.
- **Concluída quando:** o backend conversa com um LLM usando a chave do `.env`.

## Fase 7 — RAG
- Pacote `rag`: ingestão de sinopses e regras da biblioteca.
- Chunking, embeddings, banco vetorial e respostas sobre o acervo.
- **Concluída quando:** perguntas sobre livros/regras são respondidas com contexto recuperado.

## Fase 8 — Agentes de IA
- Pacote `agent`: tool calling (consultar livros, calcular multas, reservar).
- Memória, MCP e controle de permissões.
- **Concluída quando:** o agente executa ferramentas reais com permissões controladas.

## Evoluções futuras (fora da trilha principal)
- **Front-end Java + HTML/CSS em projeto separado (outra origem) e CORS:** especificado em `docs/specs/frontend-integration.md`. Implementar somente quando entrar no cronograma; não altera a ordem das Fases 0–8.

## Critérios gerais
- Blocos pequenos, explicados e validados.
- Commits em inglês ao final de cada bloco aprovado.
- Sem `git push` pelo mentor; sem versionar `.env` ou o prompt mestre.

## Responsabilidade deste documento
**Tipo:** documento do projeto — **não é código** e não é executado.
**Para que serve:** mostrar **a ordem das fases** e o que precisa estar pronto para avançar. Consulte este arquivo para saber onde estamos e qual é o próximo passo; ele organiza o projeto, não faz parte do código.
