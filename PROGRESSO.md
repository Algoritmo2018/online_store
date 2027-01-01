# Progresso: loja virtual

Última atualização: 2027-01-01
Passo atual: 1.1 (modelo de dados)

## Regras de trabalho

- O Luis escreve e executa tudo. O Claude nunca altera ficheiros, nem o `PROGRESSO.md`.
- Um passo de cada vez, com um commit em inglês no fim de cada um (Conventional Commits).
- O frontend em React faz parte deste projeto.
- Tudo corre no Docker: MySQL, auth-service, core-service, React e testes.
- Testes: `docker compose run --rm auth-test` e `docker compose run --rm core-test`.
- Internet lenta: dependências em cache. Não usar `docker builder prune`.
- O Claude não faz downloads nem builds e avisa antes de ser preciso descarregar algo.

## Erros por corrigir

- [x] E1. Senha antiga no histórico do Git: usar uma nova no `.env`
- [x] E2. Java 21 nos `pom.xml` e nos `Dockerfile`
- [x] E3. Erros de escrita nos `SecurityConfig` e nos controllers
- [x] E4. Classes principais no pacote certo
- [x] E5. `docker-compose.yml`: caminhos do `build` errados
- [x] E6. `application.yml` lê `DB_URL`, `DB_USERNAME` e `DB_PASSWORD`
- [x] E7. Falta `docker/mysql/init.sql`
- [x] E8. `/actuator/health` bloqueado pelo `SecurityConfig`
- [x] E9. Porta 3306 ocupada: usar a 3307
- [x] E10. Aplicação liga-se à base de dados como `root`
- [x] E11. `ddl-auto: update` em vez de migrations
- [x] E12. `.gitignore` na raiz

## Plano

### Etapa 0: pôr o projeto a funcionar
- [x] 0.1 Senha fora do código e `.gitignore` (E6, E12)
- [x] 0.2 Java 21 (E2)
- [x] 0.3 Erros de escrita e compilação (E3)
- [x] 0.4 Classes principais e testes no pacote certo (E4)
- [x] 0.5 Docker Compose, `.env` e `/actuator/health` (E1, E5, E7, E8, E9, E10)
- [x] 0.6 Os dois ping a dar 200 e os testes a passar no Docker

### Etapa 1: modelo de dados
- [ ] 1.1 Completar `modelDatabase`: preço, stock, senha, perfil, pedidos, endereços e relações
- [ ] 1.2 Flyway e `ddl-auto: validate` (E11)

### Etapa 2: catálogo (core-service)
- [ ] 2.1 Categorias: migration, entidade e repository
- [ ] 2.2 Categorias: DTOs, service e controller
- [ ] 2.3 Validações e tratamento global de erros
- [ ] 2.4 Produtos com preço em `BigDecimal` e relação com categoria
- [ ] 2.5 Paginação e filtros
- [ ] 2.6 Stock
- [ ] 2.7 Testes do catálogo
- [ ] 2.8 Documentação da API (OpenAPI)

### Etapa 3: React, catálogo
- [ ] 3.1 Projeto React com Vite em `frontend/`
- [ ] 3.2 CORS no backend
- [ ] 3.3 Lista e detalhe dos produtos
- [ ] 3.4 Testes

### Etapa 4: utilizadores e login (auth-service)
- [ ] 4.1 Utilizadores e perfis
- [ ] 4.2 Registo com BCrypt
- [ ] 4.3 Login com JWT
- [ ] 4.4 core-service a validar o JWT e as permissões
- [ ] 4.5 Testes

### Etapa 5: React, login
- [ ] 5.1 Registo e login
- [ ] 5.2 Rotas protegidas e envio do JWT
- [ ] 5.3 Testes

### Etapa 6: compra (core-service)
- [ ] 6.1 Endereços
- [ ] 6.2 Carrinho
- [ ] 6.3 Pedidos, com transação e baixa de stock
- [ ] 6.4 Pagamento simulado
- [ ] 6.5 Testes

### Etapa 7: React, compra
- [ ] 7.1 Carrinho e endereços
- [ ] 7.2 Finalizar pedido e meus pedidos
- [ ] 7.3 Testes

### Etapa 8: React, administração
- [ ] 8.1 Produtos, categorias e stock
- [ ] 8.2 Testes

### Etapa 9: acabamentos
- [ ] 9.1 GitHub Actions
- [ ] 9.2 README

## Histórico

- 2026-12-31: leitura inicial, relatório e plano. Passos 0.1 a 0.4 concluídos.
- 2027-01-01: decidido correr tudo no Docker.