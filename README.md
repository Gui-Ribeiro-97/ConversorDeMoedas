# Conversor de Moedas em Java

Este projeto foi desenvolvido como parte de um desafio prático de programação.  
O objetivo é criar um **Conversor de Moedas** em Java que consome dados em tempo real da **Exchangerate API** e permite ao usuário realizar conversões diretamente pelo console.

---

## 🚀 Funcionalidades
- Menu interativo via console.
- Conversão entre **6 moedas**:
    - ARS - Peso Argentino
    - BOB - Boliviano Boliviano
    - BRL - Real Brasileiro
    - CLP - Peso Chileno
    - COP - Peso Colombiano
    - USD - Dólar Americano
- Consumo de API com `HttpClient` e tratamento de resposta via `HttpResponse`.
- Manipulação de JSON com **Gson**.
- Estrutura modular seguindo princípios de **Clean Code**.

---

## 🛠️ Tecnologias utilizadas
- **Java 21**
- **Maven**
- **Gson**
- **Exchangerate API**

---

## 📂 Estrutura do projeto
- `model` → classes de modelo para mapear o JSON da API.
- `service` → lógica de consumo da API e conversão de moedas.
- `app` → classe principal com menu interativo.

---

## ▶️ Como executar
1. Clone este repositório:
   ```bash
   git clone https://github.com/seuusuario/currency-converter-java.git