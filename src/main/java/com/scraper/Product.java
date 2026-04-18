package com.scraper;

public class Product {
    private String nome;
    private String preco;
    private String link;

    public Product(String nome, String price, String link) {
        this.nome = nome;
        this.preco = price;
        this.link = link;
    }

    public String getNome() {
        return nome;
    }

    public String getPreco() {
        return preco;
    }

    public String getLink() {
        return link;
    }
}