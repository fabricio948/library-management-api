# Library Domain — modelo do Sistema de Gestão de Biblioteca

## Visão geral
O sistema gerencia **livros**, **membros**, **empréstimos** e **multas**. O domínio nasce em Java puro na Fase 1 e depois é persistido com JPA/MySQL na Fase 4.

## Entidades principais

### Book
Representa um título do acervo.

| Campo | Tipo | Observação |
|---|---|---|
| `id` | `Long` | Identificador. |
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
| `id` | `Long` | Identificador. |
| `name` | `String` | Nome completo. |
| `email` | `String` | Único no sistema. |
| `status` | `MemberStatus` | `ACTIVE` ou `INACTIVE`. |

### Loan
Representa um empréstimo de um livro para um membro.

| Campo | Tipo | Observação |
|---|---|---|
| `id` | `Long` | Identificador. |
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
| `id` | `Long` | Identificador. |
| `loan` | `Loan` | Empréstimo que originou a multa. |
| `amount` | `BigDecimal` | Valor da multa. |
| `status` | `FineStatus` | `PENDING`, `PAID` ou `WAIVED`. |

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

## Evolução planejada
- **Identificadores:** hoje as entidades usam `Long`. Em um bloco de `refactor` ainda na Fase 1, os IDs de `Book`, `Member`, `Loan` e `Fine` serão migrados para **UUID** (`java.util.UUID`, ex.: `550e8400-e29b-41d4-a716-446655440000`), gerando identificadores aleatórios e únicos. Código e este documento serão atualizados no mesmo bloco.

## Responsabilidade deste documento
**Tipo:** documento do projeto — **não é código** e não é executado.
**Para que serve:** descrever **o que o sistema gerencia** (livros, membros, empréstimos e multas) e **quais regras de negócio** valem. O código das próximas fases deve implementar o que está aqui; este arquivo é a referência do negócio, não a implementação.
