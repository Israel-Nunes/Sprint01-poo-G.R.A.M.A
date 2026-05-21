# SIMA - Sistema Inteligente de Monitoramento Ambiental

## Challenge Sprint 1 - FIAP

Projeto desenvolvido para o Challenge Sprint 1 com o objetivo de construir um sistema de monitoramento e priorização de roçada da vegetação em rodovias.

O sistema simula trechos de rodovia, registra o crescimento da vegetação e associa equipes de manutenção aos trechos considerados críticos.

---

# Objetivo do Projeto

Desenvolver um protótipo em Java utilizando Programação Orientada a Objetos (POO) para representar:

- Trechos de rodovia
- Crescimento da vegetação
- Equipes de manutenção
- Monitoramento de áreas críticas

O projeto foi desenvolvido em console (terminal), seguindo os conceitos fundamentais de:

- Classes e Objetos
- Métodos e Comportamentos
- Encapsulamento
- Getters e Setters
- Validação de dados
- Clean Code

---

# Funcionalidades

✅ Cadastro de trechos de rodovia

✅ Registro do crescimento da vegetação

✅ Validação para impedir valores negativos

✅ Associação de equipes de manutenção

✅ Identificação de trechos críticos

✅ Testes básicos do sistema

---

# Estrutura do Projeto

```text
src/
└── br/com/sima
    ├── SistemaPrincipal.java
    ├── TrechoRodovia.java
    ├── TrechoRodoviaTest.java
    └── EquipeManutencao.java
```

---

# Tecnologias Utilizadas

- Java
- Programação Orientada a Objetos (POO)
- IntelliJ IDEA
- Git e GitHub

---

# Conceitos Aplicados

## Classes e Objetos

A classe `TrechoRodovia` representa o modelo genérico de um trecho de rodovia, contendo informações como:

- quilômetro inicial
- quilômetro final
- nível da vegetação

Já os objetos representam instâncias específicas desse modelo.

### Pergunta de Reflexão

### Por que `TrechoRodovia` é uma classe e "BR-116 KM 10 ao 15" é um objeto?

Porque `TrechoRodovia` representa um modelo genérico de trecho rodoviário, enquanto `"BR-116 KM 10 ao 15"` é uma instância específica desse modelo, possuindo valores próprios para quilometragem e vegetação.

---

## Métodos e Comportamentos

O método:

```java
registrarCrescimento(double taxa)
```

foi criado para simular o crescimento da vegetação ao longo do tempo.

### Pergunta de Reflexão

### Como um método difere de uma função solta em programação estruturada?

Um método pertence a um objeto e atua diretamente sobre seus dados e estados, enquanto uma função solta não está associada a nenhum objeto específico.

---

## Encapsulamento

O atributo:

```java
private double nivelVegetacao;
```

foi definido como privado para proteger os dados do sistema.

A atualização da vegetação ocorre através de métodos controlados e validados.

### Pergunta de Reflexão

### Se o `nivelVegetacao` fosse público, que problema poderia acontecer?

Qualquer programador poderia alterar o valor da vegetação sem validação, permitindo números inválidos e comprometendo o sistema de monitoramento e priorização da Motiva.

---

# Testes Realizados

Foram realizados testes simples para validar:

- Crescimento correto da vegetação
- Bloqueio de valores negativos
- Funcionamento da lógica principal

---

# Exemplo de Saída do Sistema

```text
=== SISTEMA SIMA ===

Trecho 1 -> KM 10 ao 15
Vegetação: 12 cm

Novo nível de vegetação: 17 cm

--------------------------

Trecho 2 -> KM 40 ao 50
Vegetação: 25 cm

ALERTA:
Trecho crítico identificado.

Equipe responsável: Equipe Alpha
Responsável: Carlos Silva
```

---

# Integrantes

## Turma: 2CCPG

- Thiago Sobral de Alvarenga - RM: 562695
- Pedro Miranda Campos Riato - RM: 562117
- Israel Karacsony de Camargo Nunes - RM: 563435
- Diego Antonio Silva Mendes - RM: 565509
- Giovanni de Lela Anjos Costa - RM: 563066
- Gabriel Hiro Nakamura - RM: 562221