<h1 align="center">Sistema de Gestão de Biblioteca</h1>

<p align="center">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=500&pause=1000&color=ED8B00&center=true&vCenter=true&width=650&lines=Projeto+acad%C3%AAmico+em+Java;POO%2C+cole%C3%A7%C3%B5es%2C+exce%C3%A7%C3%B5es+e+persist%C3%AAncia" alt="Apresentação animada" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Paradigma-POO-4479A1?style=for-the-badge" alt="Programação orientada a objetos" />
  <img src="https://img.shields.io/badge/Status-Projeto%20acad%C3%AAmico-blue?style=for-the-badge" alt="Projeto acadêmico" />
</p>

## Sobre o projeto

O **Sistema de Gestão de Biblioteca** é uma aplicação de linha de comando desenvolvida em Java para simular operações básicas de uma biblioteca. O sistema permite cadastrar livros e revistas, realizar empréstimos, registrar devoluções e consultar o acervo e os empréstimos ativos.

O projeto foi desenvolvido para praticar conceitos de Programação Orientada a Objetos e organização de dados, incluindo persistência simples em arquivo de texto.

## Funcionalidades

- Cadastro de livros com nome e descrição.
- Cadastro de revistas com edição e nome.
- Busca de itens pelo nome.
- Realização de empréstimos associados a um usuário.
- Bloqueio de novo empréstimo quando o item já está emprestado.
- Devolução de itens.
- Listagem do acervo e dos empréstimos ativos.
- Salvamento e carregamento do acervo usando o arquivo `acervo.txt`.

> **Observação sobre a persistência:** nesta versão, o acervo é salvo em arquivo texto. Os empréstimos ativos são mantidos em memória e não são restaurados após o encerramento do programa.

## Tecnologias e conceitos

- **Java** — linguagem utilizada no desenvolvimento.
- **Programação Orientada a Objetos:** abstração, encapsulamento, herança e polimorfismo.
- **Classes abstratas:** classe base `Emprestavel`, especializada por `Livro` e `Revista`.
- **Coleções:** uso de `ArrayList` para organizar o acervo e os empréstimos.
- **Exceções personalizadas:** `ItemIndisponivelException`.
- **Manipulação de arquivos:** leitura e escrita com `BufferedReader`, `BufferedWriter` e `FileWriter`.
- **API de data e hora:** uso de classes do pacote `java.time`.

## Estrutura do projeto

```text
Sistema-de-Gestao-de-Biblioteca/
├── Main/
│   └── src/
│       └── coiso/
│           ├── Biblioteca.java
│           ├── Emprestavel.java
│           ├── Emprestimo.java
│           ├── ItemIndisponivelException.java
│           ├── Livro.java
│           ├── Main.java
│           ├── Revista.java
│           └── Usuario.java
└── acervo.txt
```

## Como executar

**Pré-requisitos:** JDK instalado e uma IDE Java, como IntelliJ IDEA, ou compilador disponível no terminal.

1. Clone o repositório:
   ```bash
   git clone https://github.com/Elias-official/Sistema-de-Gestao-de-Biblioteca.git
   ```
2. Abra o projeto na sua IDE.
3. Localize a classe principal `Main`, dentro do pacote `coiso`.
4. Execute o método `main`.

O programa utiliza o arquivo `acervo.txt` no diretório de trabalho para carregar e salvar os itens cadastrados. Mantenha esse arquivo no local esperado pela execução ou permita que o programa o crie ao salvar o acervo.

## Menu da aplicação

| Opção | Ação |
|---|---|
| 1 | Cadastrar livro |
| 2 | Cadastrar revista |
| 3 | Realizar empréstimo |
| 4 | Devolver item |
| 5 | Listar acervo |
| 6 | Listar empréstimos ativos |
| 0 | Salvar o acervo e encerrar |

## Possíveis melhorias

- Persistir também os empréstimos ativos.
- Armazenar uma data completa para o prazo de devolução, usando `LocalDateTime` ou `LocalDate`.
- Validar identificadores de usuários e impedir cadastros duplicados.
- Melhorar o tratamento de erros de leitura e gravação.
- Separar os arquivos de dados do código-fonte e configurar um diretório de dados.

## Autor

**Elias Teixeira Santana Junior**  
Estudante de Análise e Desenvolvimento de Sistemas.

[![GitHub](https://img.shields.io/badge/GitHub-Elias--official-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Elias-official)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Conectar-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/elias-junioroficial/)

---
<sub>Projeto acadêmico desenvolvido para praticar Java e fundamentos de engenharia de software.</sub>
