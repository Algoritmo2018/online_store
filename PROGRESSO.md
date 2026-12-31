# Progresso: loja virtual

Última atualização: 2026-12-31
Passo atual: nenhum (plano à espera de aprovação)

## Estado

| Funcionalidade | Estado | Observação |
|---|---|---|
| Base do projeto | Incompleto | Dois serviços criados, mas nenhum compila |
| Docker | Incompleto | Caminhos, versão do Java e variáveis por corrigir |
| Produtos | Em falta | Só rascunho em `modelDatabase`, sem preço |
| Categorias | Em falta | Só rascunho em `modelDatabase` |
| Stock | Em falta | |
| Utilizadores | Em falta | Só rascunho em `modelDatabase`, sem senha nem perfil |
| Login e permissões | Incompleto | Existe `SecurityConfig`, mas não há login |
| Carrinho | Em falta | Só o nome em `modelDatabase` |
| Pedidos | Em falta | |
| Pagamento simulado | Em falta | |
| Endereços | Em falta | |
| Validações | Em falta | Dependência instalada, sem uso |
| Tratamento de erros | Em falta | |
| Paginação | Em falta | |
| Migrations | Em falta | Usa `ddl-auto: update` |
| Testes | Incompleto | Só `contextLoads`, que ainda não passa |
| Documentação da API | Em falta | |

## Erros por corrigir

- [ ] E1. Senha da base de dados escrita nos dois `application.yml` e guardada no Git
- [ ] E2. `java.version` é 27, mas o JDK instalado é o 21 e o Docker usa o 17
- [ ] E3. Erros de escrita nos dois `SecurityConfig` e nos dois controllers
- [ ] E4. Classe principal em `auth_service` / `core_service`: o Spring não encontra os controllers nem o `SecurityConfig`
- [ ] E5. `docker-compose.yml`: `build` aponta para pastas que não existem
- [ ] E6. `docker-compose.yml`: `DB_URL`, `DB_USERNAME` e `DB_PASSWORD` não são lidas pelo `application.yml`
- [ ] E7. `docker-compose.yml`: falta `docker/mysql/init.sql`
- [ ] E8. `/actuator/health` vai ficar bloqueado depois de corrigir E4, e o healthcheck do Docker falha
- [ ] E9. Porta 3306 já ocupada na máquina: conflito com o MySQL do Docker
- [ ] E10. Aplicação liga-se à base de dados como `root`
- [ ] E11. `ddl-auto: update` em vez de migrations
- [ ] E12. Falta `.gitignore` na raiz (necessário antes de criar o `.env`)

## Plano

### Etapa 0: pôr o projeto a funcionar
- [ ] 0.1 Alinhar o Java na versão 21 (`pom.xml` e `Dockerfile`) (E2)
- [ ] 0.2 Corrigir os erros de escrita e compilar (E3)
- [ ] 0.3 Mover as classes principais e os testes para o pacote certo (E4)
- [ ] 0.4 Tirar a senha do código, criar `.gitignore` na raiz e trocar a senha (E1, E6, E12)
- [ ] 0.5 Corrigir o Docker Compose e libertar `/actuator/health` (E5, E7, E8, E9, E10)
- [ ] 0.6 `/auth/ping` e `/core/ping` a responder 200 e testes a passar

### Etapa 1: modelo de dados
- [ ] 1.1 Completar `modelDatabase`: preço, stock, senha, perfil, pedidos, endereços e relações
- [ ] 1.2 Instalar o Flyway e mudar para `ddl-auto: validate` (E11)

### Etapa 2: catálogo (core-service)
- [ ] 2.1 Categorias: migration, entidade e repository
- [ ] 2.2 Categorias: DTOs, service e controller
- [ ] 2.3 Validações e tratamento global de erros
- [ ] 2.4 Produtos com preço em `BigDecimal` e relação com categoria
- [ ] 2.5 Paginação e filtros
- [ ] 2.6 Stock
- [ ] 2.7 Testes do catálogo
- [ ] 2.8 Documentação da API (OpenAPI)

### Etapa 3: utilizadores e login (auth-service)
- [ ] 3.1 Utilizadores e perfis
- [ ] 3.2 Registo com senha cifrada (BCrypt)
- [ ] 3.3 Login com JWT
- [ ] 3.4 core-service a validar o JWT
- [ ] 3.5 Permissões: só o gestor altera o catálogo
- [ ] 3.6 Testes de login e permissões

### Etapa 4: compra (core-service)
- [ ] 4.1 Endereços
- [ ] 4.2 Carrinho
- [ ] 4.3 Pedido a partir do carrinho, com transação e baixa de stock
- [ ] 4.4 Pagamento simulado e estados do pedido
- [ ] 4.5 Testes do fluxo de compra

### Etapa 5: acabamentos
- [ ] 5.1 Testes automáticos no GitHub Actions
- [ ] 5.2 README com instruções para correr o projeto
- [ ] 5.3 Frontend em React (referido no README, fora deste plano por agora)

## Histórico

- 2026-12-31: leitura inicial do projeto, relatório e plano.
