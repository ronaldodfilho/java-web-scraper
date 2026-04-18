package com.scraper;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;

public class ScraperService {

    private static final String BASE_URL = "https://books.toscrape.com/catalogue/page-";

    public List<Product> scrape(int pages) {
        List<Product> products = new ArrayList<>();

        for (int i = 1; i <= pages; i++) {
            try {
                String url = BASE_URL + i + ".html";
                System.out.println("Coletando: " + url);

                Document doc = Jsoup.connect(url).get();
                Elements items = doc.select(".product_pod");

                for (Element item : items) {
                    String nome = item.select("h3 a").attr("title");
                    String precoRaw = item.select(".price_color").text();
                    String preco = precoRaw.replace("£", "").trim();
                    String link = item.select("h3 a").attr("href");

                    products.add(new Product(
                            nome,
                            preco,
                            "https://books.toscrape.com/catalogue/" + link
                    ));
                }

            } catch (Exception e) {
                System.out.println("Erro na página " + i + ": " + e.getMessage());
            }
        }

        return products;
    }
}
