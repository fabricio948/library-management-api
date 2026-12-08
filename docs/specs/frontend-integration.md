# Frontend Integration — front-end Java + HTML/CSS e CORS

## Status
**Evolução futura (backlog).** Este documento registra um requisito para depois da trilha principal. Ele **não altera** a ordem das Fases 0–8 nem o cronograma atual.

## Contexto
O projeto terá, no futuro, um front-end com **Java + HTML/CSS embutido** (renderização no servidor) para consumir a API REST. O front-end ficará em **uma pasta/projeto separado**, portanto será servido de **outra origem** (porta/host diferente). O navegador aplicará a política de mesma origem, e a API precisará de **CORS habilitado** para permitir o acesso.

## Escopo previsto
- Front-end em Java com HTML/CSS embutido, em um **projeto separado** (outra pasta).
- Consumo dos endpoints REST da API.
- Configuração de CORS na API para permitir a origem do front-end (desenvolvimento e produção).

## Diretrizes para quando o bloco começar
- Criar a configuração no pacote `config` (ex.: `WebMvcConfigurer` ou `CorsConfigurationSource`).
- Ler as origens permitidas do `.env` (ex.: `CORS_ALLOWED_ORIGINS`), sem hardcode.
  ```bash
  CORS_ALLOWED_ORIGINS=http://localhost:3000   # ajustar à porta real do front-end
  ```
- Restringir métodos e headers ao necessário; não usar `*` quando houver credenciais.
- Documentar as origens de desenvolvimento e produção.
- Testar o preflight (`OPTIONS`) e os endpoints reais no Bruno/navegador.
- Manter a API funcionando sem o front-end (modularidade).

## Onde entra no processo
- Não criar uma nova fase agora.
- Quando o front-end entrar no cronograma, criar um bloco próprio na fase correspondente e a branch `study/frontend-integration`.
- Este documento deve ser atualizado com as decisões reais antes de qualquer implementação.

## Responsabilidade deste documento
**Tipo:** documento do projeto — **não é código** e não é executado.
**Para que serve:** registrar o requisito futuro de front-end Java + HTML/CSS e CORS, para que ele não seja esquecido nem antecipado. Ele organiza o backlog; não faz parte do código.
