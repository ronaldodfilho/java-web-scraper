package com.scraper;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        ScraperService scraper = new ScraperService();

        List<Product> products = scraper.scrape(5);

        try {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();

            FileWriter writer = new FileWriter("data/produtos.json");
            gson.toJson(products, writer);
            writer.close();

            System.out.println("Sucesso! Dados salvos em data/produtos.json");

        } catch (Exception e) {
            System.out.println("Falha! Erro ao salvar JSON: " + e.getMessage());
        }
    }
}
