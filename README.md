Projeto Demo – Sistema de Cadastro e Listagem

Este projeto é um sistema simples desenvolvido para cadastro e listagem de clientes, alunos, professores, coordenadores e eventos, utilizando Spring Boot, Thymeleaf e o banco de dados H2.
Foi desenvolvido como parte do curso de Desenvolvimento de Sistemas do SENAI, com objetivo didático de entender o fluxo de integração entre front-end, back-end e banco de dados.

Funcionalidades

Cadastrar, listar, editar e excluir:

Clientes
Alunos
Professores
Coordenadores
Eventos

Página inicial com menu central de navegação.
Integração completa com banco de dados H2.
Visualização das listas e cadastro diretamente no navegador.

Estrutura do Projeto

Model: Classes Java que representam cada entidade (Cliente, Aluno, Professor, Coordenador, Evento).

Repository: Interfaces para persistência de dados no H2.

Controller: Gerencia a interação com o usuário e coordena o fluxo entre o front-end e o banco de dados.

Templates (Thymeleaf): Páginas HTML para cadastro e listagem de registros.

HomeController & index.html: Página inicial com links para todas as entidades.

URLs de Acesso

Página principal do sistema: http://localhost:8088/

Console do banco H2: http://127.0.0.1:8088/h2-console

Observações

O projeto foi iniciado a partir do Spring Initializr, garantindo a estrutura básica do Spring Boot.

Para rodar o projeto, utilize o NetBeans:

Clean and Build para compilar.

Run File no DemoApplication.java para iniciar o servidor.

Toda a integração é automática: ao cadastrar um novo registro, ele é salvo no banco H2 e aparece imediatamente na lista.
