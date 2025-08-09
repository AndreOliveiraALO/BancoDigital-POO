# 💰 Sistema Bancário - Bootcamp DIO/Santander

[![NPM](https://img.shields.io/npm/l/react)](https://github.com/AndreOliveiraALO/dslist/blob/main/LICENSE)

Projeto desenvolvido como parte do **Bootcamp Java Back-End** da [DIO](https://web.dio.me/) em parceria com o **Santander**.

O objetivo é simular um **sistema bancário** com operações básicas, aplicando conceitos de **POO** e boas práticas de programação.

---

## 🚀 Tecnologias Utilizadas
- **Java 17+**
- **Paradigma Orientado a Objetos (POO)**
- **Interfaces**
- **Classes Abstratas**
- **Herança**
- **Polimorfismo**
- **Collections API**

---

## 🏗 Estrutura do Projeto

### Entidades
- **Banco** → Gerencia as contas e lista clientes sem duplicatas.
- **Cliente** → Representa os dados cadastrais.
- **Conta** *(abstrata)* → Classe base que implementa a interface `IConta`, contendo as operações comuns (`sacar`, `depositar`, `transferir`).
- **ContaCorrente** → Herda de `Conta`, com comportamentos específicos.
- **ContaPoupanca** → Herda de `Conta`, com comportamentos específicos.

---

## 📌 Funcionalidades
- Criar clientes e associar contas.
- Depósito, saque e transferência entre contas.
- Impressão de extratos.
- Listagem de clientes sem duplicatas, mesmo que possuam mais de uma conta.

---

## 📂 Estrutura de Pastas
```
src/
  ├── App.java
  └── src/Entities
      ├── Banco.java
      ├── Cliente.java
      ├── IConta.java
      ├── Conta.java
      ├── ContaCorrente.java
      └── ContaPoupanca.java
```
---

## ▶️ Como Executar
1. Clone este repositório:
  ```bash
     git clone https://github.com/AndreOliveiraALO/sistema-bancario-dio.git
  ```

2. Abra no VS Code ou outra IDE Java.

3. Compile e execute:
  
  ```
    javac src/*.java
    java -cp src App
  ```

## 👨‍💼 Autor

[![LinkedIn](https://img.shields.io/badge/-André%20Luiz%20de%20Oliveira-blue?logo=linkedin\&style=flat-square)](https://www.linkedin.com/in/andre-oliveira-a9a4281b0/)


