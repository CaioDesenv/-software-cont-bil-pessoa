# Demo - Sistema de Controle Financeiro

Este repositório contém um pequeno aplicativo de console Java para gerenciamento de categorias, obrigações (despesas) e receitas.

## Estrutura importante
- Código fonte: `src/main/java/com/example`
- Dados em JSON (persistência local): `data/` (ex.: `data/obligations.json`, `data/categories.json`)
- Projeto Maven: `pom.xml`

## Requisitos
- JDK 17+ (testado com JDK 21)
- Maven 3.6+

Recomendo ter o Maven instalado globalmente. Se preferir, você pode gerar o Maven Wrapper no seu ambiente com Maven:

```bash
# Gera mvnw (execute localmente uma vez se tiver mvn instalado)
cd f:/Projetos_java/demo
mvn -N io.takari:maven:wrapper
```

Depois disso você pode usar `./mvnw` (Linux/macOS) ou `mvnw.cmd` (Windows).

## Como compilar
No PowerShell/CMD (Windows) ou Git Bash (se o `mvn` estiver no PATH):

```bash
cd f:/Projetos_java/demo
mvn clean compile -DskipTests
```

Ou usando o wrapper (se criado):

```bash
# Windows
mvnw.cmd clean compile -DskipTests
# Git Bash / Linux
./mvnw clean compile -DskipTests
```

## Como rodar a aplicação (modo desenvolvimento)
Você pode executar a classe `com.example.Main` via plugin `exec:java`:

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.1.0:java -Dexec.mainClass="com.example.Main" -Dexec.classpathScope=runtime
```

Ou empacotar e executar com `java` (útil para checar o classpath):

```bash
mvn clean package -DskipTests
java -cp "target/classes;$(mvn -q -Dexec.executable=echo -Dexec.args='%classpath' --non-recursive exec:exec)" com.example.Main
```

Se preferir, apenas rode:

```bash
mvn -Dexec.mainClass="com.example.Main" exec:java
```

## Executar testes

```bash
mvn test
```

Para rodar um teste específico (ex.: `RevenueTest`):

```bash
mvn -Dtest=RevenueTest test
```

## Dados e compatibilidade
- Os arquivos JSON de dados ficam em `data/`. Antes de qualquer alteração automática, o app cria/usa esses arquivos.
- Se você estiver atualizando o software a partir de uma versão antiga, pode haver campos legados nos JSONs (ex.: `installmentAmount`). O aplicativo foi tornado tolerante a propriedades desconhecidas (Jackson `@JsonIgnoreProperties`) para evitar falhas de carregamento; contudo, recomenda-se fazer backup dos arquivos antes de executar atualizações.

Faça backup manualmente:

```powershell
copy "f:\Projetos_java\data\obligations.json" "f:\Projetos_java\data\obligations.json.bak"
```

## Problemas conhecidos e soluções rápidas
- "bash: mvn: command not found" no Git Bash:
  - Exporte o PATH para o bin do Maven no Git Bash ou use PowerShell/CMD onde `mvn` funciona.
  - Exemplo (Git Bash):
    ```bash
    export PATH="/c/Apache/maven/apache-maven-3_9_11/bin:$PATH"
    mvn -v
    ```
- Erros de Lombok no IDE:
  - Habilite Annotation Processing na sua IDE (IntelliJ/VSCode Java). Maven baixa o lombok durante `mvn compile`.
- Erro ao salvar/ler JSON (Jackson):
  - Verifique se `data/` existe e é gravável.
  - Verifique se os arquivos JSON estão bem formados. Em caso de erro, restaure do backup.

## Mudanças recentes importantes
- Removida ambiguidade entre pacotes `com.example.model` e `com.example.models` — o projeto agora usa `com.example.model`.
- Evitamos serialização recursiva entre `Obligation` e `Installment` com `@JsonManagedReference` / `@JsonBackReference`.
- Adicionada tolerância a propriedades desconhecidas (migração de dados) com `@JsonIgnoreProperties(ignoreUnknown = true)` nas classes de modelo.

## Próximos passos sugeridos
- (Opcional) Gerar `mvnw` para rodar sem instalar Maven globalmente.
- (Opcional) Implementar migração automática dos campos legados (se desejar que `installmentAmount` seja convertido automaticamente em installments).

Se quiser, eu posso gerar o Maven Wrapper, adicionar um script de migração dos JSONs ou atualizar a documentação com comandos específicos do seu ambiente. Diga o que prefere.