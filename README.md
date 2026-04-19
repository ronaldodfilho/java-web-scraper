# ☕ Java Web Scraper

Projeto de web scraping desenvolvido em Java para coleta automatizada de dados de produtos em páginas de e-commerce.

## 🚀 Sobre o projeto

Esta aplicação realiza a extração de dados diretamente de páginas HTML utilizando a biblioteca Jsoup, processando e estruturando as informações para uso posterior.

O projeto foi desenvolvido com foco em boas práticas de backend, organização de código e manipulação de dados.

---

## 🧠 Funcionalidades

- 🔍 Coleta automatizada de dados em múltiplas páginas
- 📦 Extração de nome, preço e link dos produtos
- 🧹 Normalização de dados (remoção de símbolos monetários)
- 📄 Exportação dos dados em:
  - JSON (estrutura para sistemas)
  - CSV (estrutura para análise)

---

## 🛠️ Tecnologias utilizadas

- Java 17
- Maven
- Jsoup
- Gson

---

## 📂 Estrutura do projeto

java-web-scraper/
│
├── src/main/java/com/scraper/
│ ├── Main.java
│ ├── ScraperService.java
│ └── Product.java
│
├── data/
│ ├── products.json
│ └── products.csv
│
├── pom.xml
└── README.md


---

## ▶️ Como executar

### Pré-requisitos
- Java 17+
- Maven (ou IntelliJ com suporte Maven)

### Executando o projeto

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="com.scraper.Main"


Exemplo de saída
JSON
{
  "name": "Sapiens",
  "price": "54.23",
  "link": "https://books.toscrape.com/..."
}

🎯 Objetivo

Demonstrar habilidades em:

Web scraping
Manipulação e processamento de dados
Desenvolvimento backend com Java
Organização de código com POO

📈 Possíveis melhorias

Integração com banco de dados
Criação de API REST
Agendamento automático de coleta (cron)
Tratamento avançado de erros e logs

👨‍💻 Autor
Ronaldo Dutra Filho

