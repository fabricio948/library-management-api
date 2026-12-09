# Coding Standards — padrões de código do projeto

## Idioma e nomes
- Explicações, planos e comentários: **português**.
- Pastas, arquivos, classes, métodos, variáveis, DTOs, endpoints, branches e commits: **inglês**.
- Nomes reveladores: o nome deve dizer **o que** faz e **por quê**, sem abreviações obscuras.
- Convenções Java:
  - Classes/records/enums: `PascalCase` (ex.: `LibraryService`).
  - Métodos e variáveis: `camelCase` (ex.: `calculateFine`).
  - Constantes: `UPPER_SNAKE_CASE` (ex.: `MAX_ACTIVE_LOANS`).
  - Pacotes: minúsculos (`domain`, `service`, `controller`).

## Clean Code
- **SRP:** cada classe e método com uma única responsabilidade.
- Métodos pequenos; evitar parâmetros demais e blocos profundos.
- **Sem duplicação:** extrair comportamento comum em vez de copiar.
- **Sem valores mágicos:** usar constantes ou configuração (ex.: `LOAN_PERIOD_DAYS = 14`).
- Comentários apenas para explicar o **porquê** de uma regra; o código deve explicar o **como**.

## Arquitetura em camadas
```
controller → service → repository
      ↘ dto/mapper ↗        domain
```
- `controller`: recebe HTTP, valida entrada e devolve resposta; não contém regra de negócio.
- `dto` + `mapper`: contrato de entrada/saída; entidades nunca são expostas na API.
- `service`: regras de negócio e orquestração.
- `domain`: modelos/entidades e regras essenciais do domínio.
- `repository`: persistência; não contém regra de negócio.
- Dependências apontam para o domínio; camadas externas não vazam para dentro.

## Injeção de dependência
- Sempre via **construtor** e campos `final`.
- Primeiro mostrar a montagem manual com `new`; depois a gestão de beans pelo Spring (`@Service`, `@Repository`, `@Configuration`, `@Bean`).

## Regras de negócio e valores
- Valores monetários (multas) sempre com `BigDecimal`, nunca `double`/`float`.
- Datas com `java.time` (`LocalDate`, `LocalDateTime`), nunca `Date`/`Calendar`.
- Exceções de domínio específicas; tratamento global com `@RestControllerAdvice`.
- Não engolir exceções: tratar, traduzir ou propagar com contexto.

## API REST
- URLs plurais em inglês: `/api/v1/books`.
- Verbos corretos: `GET`, `POST`, `PUT`, `PATCH`, `DELETE`.
- Status corretos: `200`, `201`, `204`, `400`, `404`, `409`, `401`, `403`.
- Erros com corpo consistente (timestamp, status, code, message, path).
- Validação de entrada com `@Valid` e DTOs.

## Testes (a partir da Fase 5)
- JUnit 5 + Mockito.
- Testar regras de negócio no `service` e o contrato HTTP no `controller`.
- Nome dos testes em inglês, descrevendo o comportamento esperado.

## Git
- Commits diretamente na `main` (projeto de estudo, sem branches de tópico).
- Conventional Commits em inglês.
- Nunca versionar `.env`, credenciais ou o `prompt-bootcamp-java.md`.

## Responsabilidade deste documento
**Tipo:** documento do projeto — **não é código** e não é executado.
**Para que serve:** definir **as regras que o código deve seguir** (nomes, organização, camadas e boas práticas). Consulte este arquivo ao escrever ou revisar qualquer código Java; ele orienta o código, mas não faz parte dele.
