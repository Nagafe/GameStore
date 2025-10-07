# 🎮 Projeto GameStore com JPA e Hibernate

Este é um projeto simples em Java para demonstrar o uso do **JPA (Java Persistence API)** com a implementação do **Hibernate** para mapeamento objeto-relacional (ORM). O objetivo é criar, configurar e persistir uma entidade `GameStore` em um banco de dados relacional.

-----

## 🚀 Status do Projeto

> 🚧 Projeto concluído (para fins de estudo) 🚧

-----

## ⚙️ Funcionalidades

  - **Mapeamento Objeto-Relacional**: Mapeamento da classe Java `GameStore` para uma tabela de banco de dados chamada `Jogo`.
  - **Persistência de Dados**: Exemplo de como salvar (persistir) objetos no banco de dados usando `EntityManager`.
  - **Configuração JPA**: Utilização de anotações JPA padrão (`@Entity`, `@Table`, `@Id`, `@GeneratedValue`, etc.) para configurar a entidade.

-----

## 🛠️ Tecnologias Utilizadas

  - **Java**: Linguagem de programação principal.
  - **JPA (Java Persistence API)**: Especificação para o gerenciamento de persistência e mapeamento objeto-relacional.
  - **Hibernate ORM**: Implementação da especificação JPA.
  - **[Adicionar o seu Banco de Dados aqui, ex: MySQL, PostgreSQL]**: Sistema de gerenciamento de banco de dados utilizado.

-----

## 📦 Pré-requisitos

Antes de começar, você vai precisar ter instalado em sua máquina:

  - [JDK 8](https://www.oracle.com/java/technologies/downloads/) ou superior.
  - [Maven](https://maven.apache.org/) ou [Gradle](https://gradle.org/) para gerenciamento de dependências.
  - Um servidor de banco de dados (como MySQL, PostgreSQL, etc.) instalado e em execução.

-----

## ▶️ Como Executar o Projeto

Siga os passos abaixo para executar o projeto localmente:

1.  **Clone o repositório:**

    ```bash
    git clone [URL-DO-SEU-REPOSITORIO]
    ```

2.  **Abra o projeto** na sua IDE de preferência (IntelliJ, Eclipse, VS Code).

3.  **Configure o arquivo `persistence.xml`:**
    Este arquivo (geralmente localizado em `src/main/resources/META-INF/`) é crucial. Você precisa atualizá-lo com as informações do seu banco de dados.

    *Exemplo de configuração para MySQL:*

    ```xml
    <?xml version="1.0" encoding="UTF-8"?>
    <persistence version="2.1" xmlns="http://xmlns.jcp.org/xml/ns/persistence"
                 xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                 xsi:schemaLocation="http://xmlns.jcp.org/xml/ns/persistence http://xmlns.jcp.org/xml/ns/persistence/persistence_2_1.xsd">
        <persistence-unit name="games" transaction-type="RESOURCE_LOCAL">
            <provider>org.hibernate.jpa.HibernatePersistenceProvider</provider>
            <class>Banco.GameStore</class>
            <properties>
                <property name="javax.persistence.jdbc.driver" value="com.mysql.cj.jdbc.Driver"/>
                <property name="javax.persistence.jdbc.url" value="jdbc:mysql://localhost:3306/seu_banco_de_dados?useSSL=false&amp;serverTimezone=UTC"/>
                <property name="javax.persistence.jdbc.user" value="seu_usuario"/>
                <property name="javax.persistence.jdbc.password" value="sua_senha"/>

                <property name="hibernate.dialect" value="org.hibernate.dialect.MySQL8Dialect"/>
                <property name="hibernate.hbm2ddl.auto" value="update"/> <property name="hibernate.show_sql" value="true"/>
                <property name="hibernate.format_sql" value="true"/>
            </properties>
        </persistence-unit>
    </persistence>
    ```

4.  **Crie o banco de dados** no seu servidor com o nome que você especificou no `persistence.xml`.

5.  **Execute a classe `Principal.java`**. Você pode clicar com o botão direito sobre o arquivo e selecionar "Run".

6.  **Verifique seu banco de dados**: Após a execução, uma nova linha será adicionada à tabela `Jogo` com os dados do jogo "Metroid Dread".

-----

## 📂 Estrutura do Código

  - `Banco/GameStore.java`: É a classe de **entidade** que representa um jogo. As anotações JPA definem como seus atributos são mapeados para as colunas da tabela `Jogo` no banco de dados.

  - `Execucao/Principal.java`: Contém o método `main`, que é o ponto de entrada da aplicação. Ele é responsável por:

      - Inicializar o `EntityManagerFactory` e o `EntityManager`.
      - Criar uma instância de `GameStore`.
      - Iniciar uma transação, persistir o objeto e comitar a transação no banco de dados.

-----

## 👨‍💻 Autor

Feito por **Nagafe de Oliveira Martins**.

[LinkedIn](https://www.linkedin.com/in/nagafe-martins-38509a1a3/) | [GitHub](https://github.com/Nagafe?tab=repositories) | [YouTube](https://youtu.be/Il0Nm6-lsLk)
-----
