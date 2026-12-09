# 🎬 Sistema de Gerenciamento de Sessões de Cinema

Aplicação desenvolvida em Java com **JavaFX**, destinada ao gerenciamento de um cinema. O sistema permite organizar filmes, salas de projeção, sessões e vendas de ingressos por meio de uma interface gráfica.

## 1. Requisitos para executar o projeto

Antes de executar o sistema, é necessário instalar:

- **Java JDK 17 ou superior** (recomendado: JDK 17 ou 21).
- **Apache Maven** (ou utilizar o Maven integrado ao projeto, caso disponível).
- **Visual Studio Code** (opcional, mas recomendado).
- **Extension Pack for Java**, extensão do VS Code para desenvolvimento Java.

### Instalação do Java JDK

1. Acesse: https://adoptium.net/temurin/releases/
2. Selecione a versão 17 ou superior.
3. Escolha o sistema operacional correspondente.
4. Baixe e instale o arquivo de instalação.
5. Durante a instalação, habilite as opções de configuração do `PATH` e `JAVA_HOME`, caso sejam apresentadas.

Após a instalação, abra o CMD ou terminal e execute:

```bash
java -version
javac -version
```

Se os comandos exibirem a versão instalada, o Java está configurado corretamente.

### Instalação do Maven

Caso o Maven não esteja instalado, acesse:

https://maven.apache.org/download.cgi

Após a instalação e configuração das variáveis de ambiente, verifique:

```bash
mvn -version
```

## 2. Baixar o projeto

Clone o repositório utilizando:

```bash
git clone URL_DO_REPOSITORIO
```

Entre na pasta do projeto:

```bash
cd cinema
```

Outra opção é acessar o repositório no GitHub, clicar em **Code → Download ZIP** e extrair os arquivos.

## 3. Estrutura do projeto

A organização dos arquivos segue a estrutura abaixo:

```text
cinema/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── cinema/
│       │       ├── CinemaApp.java
│       │       ├── Filme.java
│       │       ├── Sala.java
│       │       ├── Sessao.java
│       │       └── Ingresso.java
│       │
│       └── resources/
│
├── pom.xml
└── README.md
```

**Importante:** mantenha a estrutura de diretórios e os nomes dos arquivos conforme apresentados no projeto. O arquivo `pom.xml` contém as configurações do Maven e as dependências necessárias para utilização do JavaFX.

## 4. Abrir o projeto no Visual Studio Code

1. Abra o Visual Studio Code.
2. Selecione **File → Open Folder** (Arquivo → Abrir Pasta).
3. Escolha a pasta principal do projeto, onde está localizado o arquivo `pom.xml`.
4. Aguarde o carregamento dos arquivos e das dependências.
5. Abra o terminal em **Terminal → New Terminal**.

## 5. Compilar e executar o projeto

O projeto utiliza **Apache Maven** para gerenciar as dependências e executar a aplicação JavaFX.

No terminal, certifique-se de estar na pasta principal do projeto, onde está localizado o arquivo `pom.xml`.

Execute o comando:

```bash
mvn clean javafx:run
```

O Maven realizará automaticamente as seguintes operações:

- Limpeza dos arquivos gerados em compilações anteriores.
- Download das dependências necessárias.
- Compilação dos arquivos Java.
- Inicialização da aplicação JavaFX.

Após a execução, a interface gráfica do sistema deverá ser exibida.

**Observação:** na primeira execução, o Maven poderá levar alguns minutos para baixar as dependências necessárias.

## 6. Possíveis problemas e soluções

### Erro: 'java' ou 'javac' não é reconhecido

**Causa:** o JDK não está instalado corretamente ou não foi configurado no PATH.

**Solução:**
- Verifique se o JDK está instalado.
- Confira as variáveis de ambiente `PATH` e `JAVA_HOME`.
- Feche e abra novamente o terminal.
- Execute `java -version` e `javac -version`.

### Erro: 'mvn' não é reconhecido

**Causa:** o Maven não está instalado ou não foi configurado no PATH.

**Solução:**
- Instale o Apache Maven.
- Configure a variável de ambiente `MAVEN_HOME`, se necessário.
- Adicione a pasta `bin` do
