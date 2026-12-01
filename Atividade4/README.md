# Atividade 4 - CRUD com banco de dados (JavaFX + JDBC + DAO + PostgreSQL/Supabase)

Seis itens gravados no banco de dados, cada um com Create, Read, Update e Delete pela interface gráfica:
Loja, Roupa, Manequim (tem uma Roupa), Bicicleta, Trilha e Penteado.

## Estrutura

- `sql/schema.sql`: cria as 6 tabelas. `sql/dados_exemplo.sql`: dados opcionais para teste.
- `src/main/java/org/example/model`: classes (Model), agora com `id`.
- `src/main/java/org/example/dao`: `ConexaoDAO` (único acesso ao banco) e `ConfigBD` (lê o `db.properties`).
- `src/main/java/org/example/controller`: um Controller por tela.
- `src/main/resources/org/example/view`: telas `.fxml` (editáveis no Scene Builder).
- `src/main/resources/db.properties.example`: modelo do arquivo de conexão.

## Como rodar

1. No Supabase, rode `sql/schema.sql` no SQL Editor.
2. Copie `src/main/resources/db.properties.example` para `src/main/resources/db.properties` e preencha a linha `db.url` com os dados do seu projeto Supabase.
3. Abra a pasta `Atividade4` no IntelliJ como projeto Maven e execute `App.java` (ou `mvn javafx:run`).

O arquivo `db.properties` contém a senha e está no `.gitignore`: não vai para o GitHub.
