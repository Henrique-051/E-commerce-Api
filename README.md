# E-commerce em Java

Trabalho pra disciplina de Paradigmas de Programção. Fiz um sisteminha básico de loja que permite:
- Cadastrar clientes com nome e email
- Adicionar produtos com preço e quantidade
- Fazer pedidos e controlar estoque

## Arquivos

**Cliente.java**
Representa um cliente. Tem id, nome e email. Usei tudo privado com getters e setters.

**Produto.java**
Produto com id auto-incrementado, nome, preço e estoque. Implementei uns métodos estáticos pra adicionar, buscar por ID e listar tudo. O id aumenta sozinho a cada novo produto criado.

**Pedido.java**
Um pedido tem cliente, lista de produtos e total. Quando adiciona um produto, decrementa o estoque automaticamente. Se não tem estoque, lança uma exceção. Tem método pra exibir o resumo do pedido formatado.

**App.java**
É o menu principal. Usa Scanner pra ler o que o usuário digita. Tem 6 opções: cadastrar cliente, cadastrar produto, ver produtos, ver clientes, fazer pedido e sair.

## O que funciona

- Cadastro de clientes e produtos
- Listar dados
- Fazer pedido (adicionar produtos)
- Controla estoque automaticamente
- Valida entrada do usuário

## Pra rodar

javac *.java
java App

Menu com 6 opções aparece. É só digitar o número.


## Nome

*Claudio Henrique Martins Santana*
