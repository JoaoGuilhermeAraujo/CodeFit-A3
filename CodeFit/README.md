# CodeFit — Sistema de Gerenciamento de Academia

**Disciplina:** Algoritmos e Programação — 2026.2  
**Tipo de aplicação:** programa Java executado no terminal

## Sobre o projeto

O **CodeFit** é um sistema de gerenciamento de academia desenvolvido para organizar atividades do dia a dia, como o cadastro de alunos e instrutores, a atribuição de treinos e o registro de pagamentos.

O problema que o CodeFit procura resolver é a dificuldade de organizar cadastros, treinos e pagamentos quando essas informações ficam dispersas. O objetivo é reunir essas informações em um só programa e separar o que cada pessoa pode fazer. Assim, o administrador gerencia os cadastros, o instrutor acompanha os treinos e o aluno consulta as próprias informações.

A aplicação funciona pelo **terminal**, sem interface gráfica e sem banco de dados. Os dados ficam guardados na memória enquanto o programa está aberto e são perdidos ao encerrá-lo. Isso faz parte do escopo escolhido para a atividade; não é um sistema de academia pronto para uso comercial.

## Tecnologias utilizadas

- **Java:** linguagem usada para implementar as classes, os menus e as regras do sistema.
- **JDK (Java Development Kit):** necessário para compilar e executar os arquivos `.java`. Recomendamos JDK 17 ou 21.
- **Visual Studio Code (VS Code):** editor que pode ser usado para abrir e executar o projeto com suporte a Java; não é obrigatório para quem prefere o terminal.
- **Terminal:** meio pelo qual o usuário vê os menus e digita as opções.
- **GitHub:** plataforma onde o código-fonte fica disponível em um repositório público para consulta e avaliação.

Usamos apenas recursos da própria linguagem Java, incluindo classes, objetos, métodos, encapsulamento, `ArrayList`, `if/else`, `switch`, `for` e `while`. **Não utilizamos banco de dados, interface gráfica nem bibliotecas externas.**

## Funcionalidades principais

- Cadastrar, listar, pesquisar, alterar e desativar alunos e instrutores.
- Atribuir treinos a alunos e instrutores ativos, definindo descrição (por exemplo, peito ou pernas), exercícios com séries e repetições e dias por semana.
- Listar e desativar treinos de acordo com as permissões do perfil.
- Registrar e consultar pagamentos de alunos, com valor e forma de pagamento (Pix, cartão ou boleto).
- Entrar no sistema com e-mail e senha e acessar o menu correspondente ao perfil.
- Tratar algumas situações inválidas, como CPF repetido, CPF que não possui 11 dígitos, e-mails sem um único `@` com texto antes e depois ou com espaços, conflitos de e-mail entre perfis, matrícula inexistente, valores de pagamento inválidos, exercícios sem nome ou com séries e repetições menores que 1 e opções de menu incorretas.

**Limites:** a matrícula identifica o aluno no sistema. Não há planos de academia, parcelas, descontos, cobrança bancária ou pagamentos reais. O programa apenas registra os valores informados pelo usuário durante a execução.

## Perfis de acesso e permissões

O sistema tem **três perfis**, com menus separados:

| Perfil | O que pode fazer |
|---|---|
| **Administrador** | Gerencia alunos, instrutores, usuários, treinos e pagamentos. |
| **Instrutor** | Consulta informações básicas de alunos ativos, atribui treinos e lista ou desativa apenas os treinos vinculados a ele. A consulta e a seleção de alunos para treino não exibem o CPF. |
| **Aluno** | Consulta seu cadastro, seus treinos e seus pagamentos. Não acessa funcionalidades administrativas. |

Os alunos e instrutores precisam ter **uma conta de acesso e um cadastro ativo com o mesmo e-mail**. Quando o cadastro é desativado, esse perfil não consegue mais entrar no sistema. A conta do administrador é independente desses cadastros. O e-mail não pode ser compartilhado por perfis diferentes. O mesmo e-mail pode ser usado na conta de acesso e no cadastro correspondente ao mesmo perfil. A alteração de e-mail de um cadastro também atualiza sua conta vinculada, desde que o novo e-mail esteja disponível. A comparação de e-mails não diferencia maiúsculas de minúsculas.

## Como abrir e executar o projeto

O CodeFit foi desenvolvido em Java e funciona diretamente pelo terminal, sem necessidade de interface gráfica ou banco de dados. Para executá-lo, é necessário ter o Java instalado e configurado corretamente no computador.

### Requisitos para execução

- **JDK 17 ou 21:** necessário para compilar e executar o programa.
- **Visual Studio Code:** recomendado para visualizar e executar o código, com a extensão *Extension Pack for Java* instalada.
- **Terminal:** utilizado para interagir com os menus e inserir as informações solicitadas pelo sistema.

Não é necessário instalar bibliotecas externas.

Para verificar se o Java está instalado corretamente, execute no terminal:

```bash
java -version
javac -version
```

Caso os comandos mostrem as versões instaladas, o Java está disponível no terminal.

### 1. Execução pelo Visual Studio Code

1. Abra o Visual Studio Code.
2. Selecione **Arquivo > Abrir Pasta** e escolha a pasta principal do projeto, que contém `src` e `README.md`.
3. No explorador de arquivos do VS Code, abra a pasta `src`.
4. Localize e abra o arquivo `CodeFit.java`, responsável por iniciar a aplicação.
5. Clique em **Run Java**, disponível próximo ao método `main`.
6. O sistema será iniciado, exibindo o menu principal no terminal.

A partir desse menu, o usuário poderá realizar o login e acessar as funcionalidades correspondentes ao seu perfil. Caso o programa não permita digitar as opções, verifique se a execução está sendo realizada no terminal integrado do VS Code.

### 2. Execução pelo terminal

No Windows, abra o Prompt de Comando (CMD) na pasta principal do projeto e execute:

```bat
if not exist out mkdir out
javac -encoding UTF-8 -d out src\*.java
java -cp out CodeFit
```

No PowerShell do Windows, os comandos são:

```powershell
New-Item -ItemType Directory -Force out
javac -encoding UTF-8 -d out (Get-ChildItem src -Filter *.java | ForEach-Object { $_.FullName })
java -cp out CodeFit
```

No Linux ou macOS, abra o terminal na pasta principal e execute:

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
java -cp out CodeFit
```

O comando `javac` compila os arquivos Java e armazena os resultados na pasta `out`. Já o comando `java` inicia a aplicação pela classe `CodeFit`. Não é necessário utilizar scripts auxiliares.

### Funcionamento inicial

Após iniciar o programa, será apresentado o menu principal:

```text
=== ACADEMIA CODEFIT ===
1 - Entrar
0 - Encerrar
Escolha uma opção:
```

Ao selecionar a opção `1`, o sistema solicitará o e-mail e a senha do usuário. Depois da autenticação, será exibido o menu correspondente ao perfil de acesso: administrador, instrutor ou aluno.

As credenciais de demonstração estão na seção **Contas para demonstrar os três perfis**. Para encerrar a aplicação, retorne ao menu inicial e selecione `0`.

**Observação:** as informações cadastradas são armazenadas temporariamente na memória do programa. Ao encerrar a execução, os dados inseridos durante o uso não serão preservados.

## Contas para demonstrar os três perfis

| Perfil | E-mail | Senha |
|---|---|---|
| Administrador | `ronaldo@gmail.com` | `BR1010` |
| Instrutor | `tata@gmail.com` | `5678` |
| Aluno | `lipe01@gmail.com` | `1234` |

Ao iniciar, o sistema disponibiliza três contas de demonstração: **Ronaldo (administrador), Talita (instrutora) e Felipe (aluno)**. Também são criados dois cadastros fictícios: Felipe (aluno, matrícula 1) e Talita (instrutora, código 1), vinculados às respectivas contas de acesso. A conta do administrador é independente desses cadastros. Esses dados são apenas exemplos. A validação de CPF verifica apenas 11 dígitos numéricos e duplicidade, não os dígitos verificadores oficiais. A validação de e-mail é simples e não verifica a existência de uma caixa postal.

As senhas dos usuários de demonstração ficam no código para facilitar a avaliação acadêmica. Esse formato **não é apropriado para um sistema real**.

## Organização dos arquivos

O código está na pasta `src`. Na pasta principal, além de `src`, ficam somente o README e o `.gitignore`:

```text
pasta-do-projeto/
├── src/                 # 13 arquivos Java
│   ├── CodeFit.java
│   ├── Academia.java
│   ├── Menu.java
│   └── ... (demais classes Java)
├── README.md            # Este documento
└── .gitignore           # Ignora arquivos gerados e pastas locais da IDE
```

| Arquivo(s) | Responsabilidade |
|---|---|
| `CodeFit.java` | Inicia o programa, prepara os cadastros de exemplo e controla o login inicial. |
| `Menu.java` | Organiza os menus e as escolhas dos três perfis. |
| `Academia.java` | Reúne os serviços e os usuários para compartilhar os dados entre os menus. |
| `Usuario.java` e `Login.java` | Representam as contas e conferem e-mail e senha. |
| `Aluno.java` e `AlunoService.java` | Representam e gerenciam os alunos. |
| `Instrutor.java` e `InstrutorService.java` | Representam e gerenciam os instrutores. |
| `Treino.java` e `TreinoService.java` | Representam e gerenciam treinos com uma lista de exercícios (`ArrayList<String>`). |
| `Pagamento.java` e `PagamentoService.java` | Registram e consultam pagamentos. |

**Sobre o `.gitignore`:** as funcionalidades da academia estão nos 13 arquivos Java. O `.gitignore` informa ao Git que deve ignorar, por exemplo, a pasta `out` e arquivos `.class`.

## Integrantes da equipe

1. João Guilherme Araújo da Silva
2. Ana Isabel de Morais Lima
3. Eduardo Miguel Gomes dos Santos
4. Alan Guilherme Morais Almeida
5. Yan Miguel Vasconcelos Mota
