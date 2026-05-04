# 📱 Projeto iPhone - DIO

Desafio prático do bootcamp da [Digital Innovation One (DIO)](https://www.dio.me/), com o objetivo de modelar e implementar um componente iPhone utilizando os conceitos de **Programação Orientada a Objetos (POO)** em Java.

---

## 🎯 Objetivo

Modelar as funcionalidades do iPhone lançado em 2007 por Steve Jobs, representando-o como três grandes papéis:

- 🎵 Reprodutor Musical
- 📞 Aparelho Telefônico
- 🌐 Navegador na Internet

---

## 🗂️ Estrutura do Projeto

```
projeto-iphone-dio/
└── src/
    ├── ReprodutorMusical.java   # Interface
    ├── AparelhoTelefonico.java  # Interface
    ├── NavegadorInternet.java   # Interface
    ├── iPhone.java              # Classe que implementa as interfaces
    └── Main.java                # Classe de teste
```

---

## 🧩 Diagrama UML

```
                        ┌─────────────────────┐
                        │      «class»        │
                        │       iPhone        │
                        │─────────────────────│
                        │ implements:         │
                        │ - ReprodutorMusical │
                        │ - AparelhoTelefonico│
                        │ - NavegadorInternet │
                        └──────────┬──────────┘
                                   │
              ┌────────────────────┼────────────────────┐
              │                    │                    │
              ▼                    ▼                    ▼
┌─────────────────────┐ ┌────────────────────┐ ┌────────────────────┐
│    «interface»      │ │    «interface»     │ │    «interface»     │
│  ReprodutorMusical  │ │ AparelhoTelefonico │ │  NavegadorInternet │
│─────────────────────│ │────────────────────│ │────────────────────│
│ + tocar()           │ │ + ligar(numero)    │ │ + exibirPagina(url)│
│ + pausar()          │ │ + atender()        │ │ + adicionarNovaAba │
│ + selecionarMusica()│ │ + iniciarCorreioVoz│ │ + atualizarPagina()│
└─────────────────────┘ └────────────────────┘ └────────────────────┘
```

---

## 🔧 Funcionalidades

### 🎵 Reprodutor Musical
| Método | Descrição |
|---|---|
| `tocar()` | Inicia a reprodução da música |
| `pausar()` | Pausa a música em reprodução |
| `selecionarMusica(String musica)` | Seleciona uma música para tocar |

### 📞 Aparelho Telefônico
| Método | Descrição |
|---|---|
| `ligar(String numero)` | Realiza uma ligação para o número informado |
| `atender()` | Atende uma chamada recebida |
| `iniciarCorreioVoz()` | Inicia o correio de voz |

### 🌐 Navegador na Internet
| Método | Descrição |
|---|---|
| `exibirPagina(String url)` | Exibe a página da URL informada |
| `adicionarNovaAba()` | Abre uma nova aba no navegador |
| `atualizarPagina()` | Atualiza a página atual |

---

## 🚀 Como executar

**Pré-requisitos:** Java JDK instalado

```bash
# Clonar o repositório
git clone https://github.com/marialuizakoerich/Projeto-Dio-Iphone.git

# Entrar na pasta do projeto
cd Projeto-Dio-Iphone/src

# Compilar
javac *.java

# Executar
java Main
```

---

## 💡 Conceitos utilizados

- **Interfaces** — definem o contrato de cada funcionalidade
- **Polimorfismo** — a classe `iPhone` assume múltiplos papéis
- **Abstração** — separação entre o que o iPhone faz e como faz

---

## 👩‍💻 Autora

Feito por **Maria Luiza Koerich** durante o bootcamp da DIO.

[![GitHub](https://img.shields.io/badge/GitHub-marialuizakoerich-181717?style=flat&logo=github)](https://github.com/marialuizakoerich)
