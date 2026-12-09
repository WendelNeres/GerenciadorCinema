# 🎬 Sistema de Gerenciamento de Sessões de Cinema

Aplicação desenvolvida em Java para gerenciamento de um cinema, permitindo organizar filmes, salas de projeção, sessões e venda de ingressos.

## 1. Requisitos para executar o projeto

Antes de executar o sistema, é necessário instalar:

- **Java JDK 17 ou superior** (recomendado: JDK 17 ou 21).
- **Visual Studio Code** (opcional, mas recomendado).
- **Extension Pack for Java**, extensão do VS Code para desenvolvimento Java.

### Instalar o Java JDK

1. Acesse o site: https://adoptium.net/temurin/releases/
2. Selecione a versão 17 ou superior.
3. Escolha o sistema operacional Windows.
4. Baixe e instale o arquivo `.msi`.
5. Durante a instalação, habilite as opções de configuração do PATH e JAVA_HOME, caso sejam apresentadas.

Após instalar, abra o CMD ou terminal do VS Code e execute:

```bash
java -version
javac -version
```

Se os dois comandos exibirem a versão instalada, o Java está configurado corretamente.

## 2. Baixar o projeto

## Como executar agora
Uma mudança importante: o projeto agora utiliza Maven para gerenciar as dependências do JavaFX.
1. Extraia o ZIP.
2. Abra a pasta cinema no VS Code.
3. Abra o terminal nessa pasta.
4. Execute:
mvn clean javafx:run


O Maven baixará as dependências necessárias.
Uma observação importante
Consegui verificar a compilação das quatro classes de negócio (Filme, Sala, Sessao e Ingresso). Não consegui executar a compilação completa da interface neste ambiente porque o Maven não está instalado.

Minha sugestão: antes de entregar no sábado, abra o projeto no seu computador e execute o comando acima.

Se aparecer algum erro, mande um print para mim. Vamos corrigir até o sistema funcionar corretamente.

Quero que você consiga entregar um trabalho que realmente utilize JavaFX, e não apenas uma interface Swing disfarçada.

Clone o repositório:

```bash
git clone URL_DO_REPOSITORIO
```

Entre na pasta do projeto:

```bash
cd cinema
```

Outra opção é baixar o projeto diretamente pelo botão **Code → Download ZIP** no GitHub e extrair os arquivos.

## 3. Estrutura do projeto

A organização esperada dos arquivos é:

```text
cinema/
│
├── cinema/
│   ├── CinemaApp.java
│   ├── Filme.java
│   ├── Sala.java
│   ├── Sessao.java
│   └── Ingresso.java
│
└── README.md
```

**Importante:** os arquivos Java devem permanecer dentro da pasta `cinema`, respeitando os nomes das classes e os pacotes declarados no código.

## 4. Abrir o projeto no Visual Studio Code

1. Abra o Visual Studio Code.
2. Clique em **File → Open Folder** (Arquivo → Abrir Pasta).
3. Selecione a pasta principal do projeto.
4. Aguarde o VS Code carregar os arquivos.
5. Abra o terminal em **Terminal → New Terminal**.

## 5. Compilar o projeto

No terminal, certifique-se de estar na pasta principal do projeto, aquela que contém a subpasta `cinema`.

Execute:

```powershell
javac cinema\*.java
```

Esse comando compila todos os arquivos Java da aplicação.

Se não aparecer nenhuma mensagem de erro, a compilação foi concluída.

## 6. Executar o sistema

Após compilar, execute:

```powershell
java cinema.CinemaApp
```

O sistema deverá iniciar no terminal, apresentando a interface de gerenciamento de sessões de cinema.

## 7. Possíveis problemas e soluções

### Erro: 'javac' não é reconhecido

**Causa:** o JDK não está instalado ou não foi configurado no PATH.

**Solução:**
- Instale o JDK.
- Verifique a configuração das variáveis de ambiente.
- Feche e abra novamente o terminal.
- Teste `javac -version`.

### Erro: Could not find or load main class

**Causa:** o comando foi executado na pasta errada ou o pacote da classe principal não corresponde à estrutura de diretórios.

**Solução:**
- Entre na pasta principal do projeto.
- Confira se existe a pasta `cinema`.
- Verifique se `CinemaApp.java` contém `package cinema;`, quando aplicável.
- Compile novamente antes de executar.

### Erro: ClassNotFoundException

**Causa:** a classe não foi compilada ou o caminho de execução está incorreto.

**Solução:** execute novamente:

```powershell
javac cinema\*.java
java cinema.CinemaApp
```

## 8. Tecnologias utilizadas

- Java
- JDK
- Visual Studio Code

## 9. Observações

- Não é necessário instalar banco de dados para executar a versão atual, caso o código não utilize conexão externa.
- Os arquivos `.class` são gerados automaticamente durante a compilação.
- Recomenda-se utilizar a mesma versão do JDK ou uma versão compatível para evitar problemas de execução.

---

**Projeto acadêmico — Sistema de Gerenciamento de Sessões de Cinema.**
