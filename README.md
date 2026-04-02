# 🎮 Jogo da Forca em Clojure

Este projeto consiste na implementação de um jogo da forca utilizando a linguagem Clojure, com foco na aplicação de conceitos do paradigma de programação funcional.

---

## 🚀 Objetivo

Desenvolver uma aplicação simples que demonstre o uso de estruturas imutáveis, funções puras e recursão, além de comparar o paradigma funcional com o imperativo.

---

## 🧠 Conceitos Utilizados

- Programação Funcional
- Imutabilidade
- Funções puras
- Recursão com `recur`
- Uso de `map`, `filter` e `every?`
- Estruturas de dados como mapas e conjuntos (`set`)

---

## 🎮 Como Funciona

O jogo escolhe uma palavra e o usuário deve adivinhar letra por letra.  
O sistema controla os erros e exibe o progresso até a vitória ou derrota.

---

## ▶️ Como Executar

**1. Clone o repositório:**

```bash
git clone https://github.com/seu-usuario/jogo-da-forca-clojure.git
```

**2. Acesse a pasta do projeto:**

```bash
cd jogo-da-forca-clojure
```

**3. Execute o projeto:**

```bash
clojure -M -m jogo-da-forca.core
```

---

## 🔄 Paradigma Funcional vs Imperativo

Neste projeto, o estado do jogo é tratado de forma **imutável**, sendo recriado a cada interação.  
Diferente do paradigma imperativo, onde variáveis são alteradas diretamente, a abordagem funcional prioriza **previsibilidade**, **modularidade** e **redução de efeitos colaterais**.

---

Desenvolvido como atividade acadêmica para estudo de programação funcional com Clojure.
