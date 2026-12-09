# Library Domain — modelo do Sistema de Gestão de Biblioteca

## Visão geral
O sistema gerencia **livros**, **membros**, **empréstimos** e **multas**. O domínio nasce em Java puro na Fase 1 e depois é persistido com JPA/MySQL na Fase 4.

## Entidades principais

### Book
Representa um título do acervo.

| Campo | Tipo | Observação |
|---|---|---|
| `id` | `UUID` | Identificador gerado com `UUID.randomUUID()`. |
| `title` | `String` | Título do livro. |
| `author` | `String` | Autor. |
| `isbn` | `String` | Identificador único do livro. |
| `category` | `String` | Categoria/gênero. |
| `synopsis` | `String` | Sinopse; usada no RAG (Fase 7). |
| `totalCopies` | `int` | Total de exemplares. |
| `availableCopies` | `int` | Exemplares disponíveis para empréstimo. |

### Member
Representa a pessoa que pode pegar livros emprestados.

| Campo | Tipo | Observação |
|---|---|---|
| `id` | `UUID` | Identificador gerado com `UUID.randomUUID()`. |
| `name` | `String` | Nome completo. |
| `email` | `String` | Único no sistema. |
| `status` | `MemberStatus` | `ACTIVE` ou `INACTIVE`. |

### Loan
Representa um empréstimo de um livro para um membro.

| Campo | Tipo | Observação |
|---|---|---|
| `id` | `UUID` | Identificador gerado com `UUID.randomUUID()`. |
| `book` | `Book` | Livro emprestado. |
| `member` | `Member` | Membro que pegou o livro. |
| `loanDate` | `LocalDate` | Data do empréstimo. |
| `dueDate` | `LocalDate` | Data de devolução prevista. |
| `returnDate` | `LocalDate` | Data efetiva da devolução (nula enquanto ativo). |
| `status` | `LoanStatus` | `ACTIVE`, `RETURNED` ou `OVERDUE`. |

### Fine
Representa a multa por atraso na devolução.

| Campo | Tipo | Observação |
|---|---|---|
| `id` | `UUID` | Identificador gerado com `UUID.randomUUID()`. |
| `loan` | `Loan` | Empréstimo que originou a multa. |
| `amount` | `BigDecimal` | Valor da multa. |
| `status` | `FineStatus` | `PENDING`, `PAID` ou `WAIVED`. |

## Visões de leitura
- `BookSummary` é um `record` imutável (`id`, `title`, `author`, `availableCopies`) usado para listagens e exibição.
- É um **snapshot**: reflete o estado do livro no momento da criação e não muda quando o `Book` muda. Não substitui a entidade nem é persistido.

## Catálogo em memória
- `LibraryCatalog` mantém os livros em um `List<Book>` na memória (sem persistência; o repositório entra na Fase 4).
- Operações: adicionar, listar todos, buscar por `id` (`Optional<Book>`), listar disponíveis, listar títulos e contar disponíveis.
- A lista interna é privada; `getBooks()` devolve uma cópia imutável.
- As consultas usam streams (`filter`, `map`, `findFirst`, `count`) e não alteram a lista original.

## Relacionamentos
- `Member` 1:N `Loan` — um membro pode ter vários empréstimos.
- `Book` 1:N `Loan` — um livro pode ter vários empréstimos ao longo do tempo.
- `Loan` 1:0..1 `Fine` — um empréstimo pode gerar no máximo uma multa.

## Regras de negócio iniciais
- Prazo padrão de empréstimo: **14 dias** (`LOAN_PERIOD_DAYS`).
- Limite de **3 empréstimos ativos** por membro (`MAX_ACTIVE_LOANS`).
- Multa de **R$ 2,00 por dia de atraso** (`FINE_PER_DAY`), calculada com `BigDecimal`.
- Não emprestar livro sem exemplar disponível (`availableCopies == 0`).
- Não emprestar para membro `INACTIVE`.
- Ao devolver: preencher `returnDate`, marcar `RETURNED` e devolver 1 ao `availableCopies`.
- Empréstimo com `dueDate` vencida e sem devolução é marcado `OVERDUE`.
- ISBN e e-mail únicos.

> Estas regras são o ponto de partida; evoluções serão registradas aqui antes de virar código.

## Exceções de domínio

As operações proibidas pelas regras de negócio lançam exceções específicas,
todas herdando de `DomainException` (`RuntimeException`, não verificada):

| Exceção | Quando ocorre |
|---|---|
| `MemberInactiveException` | Empréstimo para membro `INACTIVE`. |
| `BookNotAvailableException` | Empréstimo sem exemplar disponível. |
| `BookCopyNotBorrowedException` | Devolução de exemplar quando todos já estão no acervo. |
| `LoanAlreadyReturnedException` | Devolução de empréstimo já `RETURNED`. |
| `FineNotApplicableException` | Multa para empréstimo não devolvido ou devolvido sem atraso. |
| `FineAlreadySettledException` | Pagamento ou isenção de multa já `PAID`/`WAIVED`. |

**Erros de contrato de entrada** continuam como `IllegalArgumentException`
(texto em branco, e-mail inválido, `totalCopies <= 0`, datas nulas ou
incoerentes) e `NullPointerException` via `Objects.requireNonNull`
(id, livro, membro ou empréstimo nulo). A distinção: entrada inválida é erro
de quem chama; exceção de domínio é regra de negócio violada com dados válidos.

## Identificadores
- Todas as entidades usam **UUID** (`java.util.UUID`), gerado com `UUID.randomUUID()` na criação.
- As quatro entidades implementam a interface `Identifiable` (`UUID getId()`), permitindo tratá-las de forma polimórfica quando só o identificador importa.
- Os IDs são aleatórios, únicos e não sequenciais, no formato `8-4-4-4-12` (ex.: `550e8400-e29b-41d4-a716-446655440000`).
- A partir da Fase 4, a geração do identificador poderá ser delegada ao JPA.

## Responsabilidade deste documento
**Tipo:** documento do projeto — **não é código** e não é executado.
**Para que serve:** descrever **o que o sistema gerencia** (livros, membros, empréstimos e multas) e **quais regras de negócio** valem. O código das próximas fases deve implementar o que está aqui; este arquivo é a referência do negócio, não a implementação.
