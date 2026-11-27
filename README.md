# Ponto Seguro

## 1. Sobre o projeto

O **Ponto Seguro** é um aplicativo desenvolvido em Java com o objetivo de ajudar mulheres a registrar denúncias de assédio ocorridas em pontos de ônibus e no interior dos ônibus.

A proposta é oferecer um canal simples para que as usuárias possam registrar situações de assédio, informar o local da ocorrência e acompanhar o andamento da denúncia. O sistema também permite que agentes consultem as denúncias e que administradores façam a análise e a aprovação ou rejeição dos registros.

O projeto foi desenvolvido como uma aplicação de console para fins acadêmicos.

## 2. Problema que o projeto busca enfrentar

Mulheres podem vivenciar situações de assédio durante seus deslocamentos no transporte público, inclusive em pontos de ônibus e dentro dos veículos. Muitas vezes, essas ocorrências não são registradas, o que dificulta a identificação de locais e situações recorrentes.

O Ponto Seguro busca contribuir para dar visibilidade a essas ocorrências por meio do registro das denúncias e da consulta aos locais informados pelas usuárias.

## 3. Integrantes

- Edson Heleno da Silva — RA 12826214537
- Nátali Mell de Oliveira Silva — RA 12826223436
- Carlos Eduardo Lima Diógenes — RA 12826215187
- Iran Vinicius Barros de Oliveira — RA 12826216598


## 4. Funcionalidades

O sistema possui as seguintes funcionalidades:

- Cadastro e login de usuários.
- Cadastro e login de agentes.
- Cadastro e login de administradores.
- Registro de denúncias de assédio, com tipo, local e descrição.
- Consulta das denúncias registradas pelo próprio usuário.
- Exclusão das próprias denúncias pelo usuário.
- Consulta de locais denunciados.
- Edição do nome e da senha pelo usuário.
- Consulta de todas as denúncias pelo agente.
- Alteração do status de uma denúncia para **Em atendimento** pelo agente.
- Aprovação ou rejeição de denúncias pelo administrador.
- Consulta e exclusão de usuários pelo administrador.
- Edição do nome do administrador.


## 5. Perfis de acesso

O sistema possui três perfis, com funcionalidades diferentes.

### Usuário

- Criar uma conta e entrar no sistema.
- Registrar denúncias informando tipo, local e descrição.
- Consultar suas próprias denúncias.
- Excluir suas próprias denúncias.
- Consultar os locais denunciados.
- Alterar seu nome e sua senha.

### Agente

- Criar uma conta e entrar no sistema.
- Consultar todas as denúncias cadastradas.
- Alterar o status das denúncias para **Em atendimento**.

### Administrador

- Criar uma conta e entrar no sistema.
- Aprovar ou rejeitar denúncias.
- Consultar os usuários cadastrados.
- Excluir usuários.
- Alterar seu próprio nome.

## 6. Status das denúncias

As denúncias podem apresentar os seguintes status:

- **Em análise:** situação inicial após o registro da denúncia.
- **Em atendimento:** quando o agente inicia o atendimento.
- **Aprovada:** quando o administrador aprova a denúncia.
- **Reprovada:** quando o administrador rejeita a denúncia.

## 7. Tecnologias e conceitos utilizados

- **Java:** linguagem de programação utilizada no desenvolvimento.
- **Programação Orientada a Objetos (POO):** organização do programa em classes e objetos.
- **Encapsulamento:** utilização de atributos privados e métodos de acesso.
- **ArrayList:** armazenamento das listas de usuários e denúncias durante a execução.
- **Scanner:** leitura das informações digitadas pelo usuário.
- **Estruturas condicionais:** `if`, `else` e `switch`.
- **Estruturas de repetição:** `for` e `do-while`.

## 8. Requisitos para executar

- Java Development Kit (JDK) instalado.
- Terminal ou prompt de comando.
- Arquivos `.java` do projeto na mesma pasta.

## 9. Como compilar e executar

Abra o terminal na pasta em que estão os arquivos `.java`.

### Compilar

```bash
javac *.java
```

### Executar

```bash
java App
```

## 10. Estrutura das classes

O projeto está organizado nas seguintes classes:

- **App.java:** classe principal, responsável por iniciar a aplicação e apresentar o menu inicial.
- **Usuario.java:** representa o usuário do sistema.
- **Agente.java:** representa o agente responsável por consultar e atender denúncias.
- **Administrador.java:** representa o administrador responsável pela análise das denúncias e pelo gerenciamento de usuários.
- **Denuncia.java:** representa uma denúncia, armazenando tipo, local, descrição, CPF do usuário responsável e status.
- **FuncoesUser.java:** reúne as funcionalidades disponíveis para o perfil de usuário.
- **FuncoesAgente.java:** reúne as funcionalidades disponíveis para o perfil de agente.
- **FuncoesAdm.java:** reúne as funcionalidades disponíveis para o perfil de administrador.

## 11. Roteiro para demonstração

Para demonstrar o funcionamento do sistema:

1. Inicie a aplicação com `java App`.
2. Acesse ou cadastre um usuário.
3. Registre uma denúncia, preenchendo tipo, local e descrição.
4. Consulte as denúncias do usuário e a listagem de locais denunciados.
5. Acesse o perfil de agente e consulte as denúncias.
6. Altere o status de uma denúncia para **Em atendimento**.
7. Acesse o perfil de administrador.
8. Aprove ou rejeite uma denúncia e demonstre as opções de gerenciamento de usuários.

---

**Ponto Seguro — Mais segurança, mais informação e mais voz para as mulheres no transporte público.**
