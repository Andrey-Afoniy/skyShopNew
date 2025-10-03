package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

public class App {
    public static void main(String[] args) {

        SimpleProduct apple = new SimpleProduct("Яблоки", 50);
        SimpleProduct banana = new SimpleProduct("Банан", 70);
        DiscountedProduct orange = new DiscountedProduct("Апельсин", 100, 20);
        DiscountedProduct milk = new DiscountedProduct("Молоко", 120, 25);
        FixPriceProduct bread = new FixPriceProduct("Хлеб");
        FixPriceProduct eggs = new FixPriceProduct("Яйца");


        Article appleArticle = new Article("Польза яблок", "Яблоки содержат много витаминов и полезны для здоровья.");

        Article bananaArticle = new Article("Как выбрать бананы", "Выбирайте бананы с желтой кожурой без темных пятен.");

        Article milkArticle = new Article("Молочные продукты", "Молоко, йогурты и сыры богаты кальцием.");

        SearchEngine searchEngine = new SearchEngine(20);

        searchEngine.add(apple);
        searchEngine.add(banana);
        searchEngine.add(orange);
        searchEngine.add(milk);
        searchEngine.add(bread);
        searchEngine.add(eggs);

        searchEngine.add(appleArticle);
        searchEngine.add(bananaArticle);
        searchEngine.add(milkArticle);

        System.out.println("=== Поиск по слову 'яблоки' ===");
        Searchable[] appleResults = searchEngine.search("яблоки");
        printSearchResults(appleResults);

        System.out.println("\n=== Поиск по слову 'банан' ===");
        Searchable[] bananaResults = searchEngine.search("банан");
        printSearchResults(bananaResults);

        System.out.println("\n=== Поиск по слову 'молоко' ===");
        Searchable[] milkResults = searchEngine.search("молоко");
        printSearchResults(milkResults);

        System.out.println("\n=== Поиск по слову 'здоровье' ===");
        Searchable[] healthResults = searchEngine.search("здоровье");
        printSearchResults(healthResults);

        System.out.println("\n=== Поиск по слову 'компьютер' ===");
        Searchable[] computerResults = searchEngine.search("компьютер");
        printSearchResults(computerResults);

        System.out.println("\n=== Демонстрация корзины ===");
        ProductBasket basket = new ProductBasket();
        basket.addProduct(apple);
        basket.addProduct(banana);
        basket.addProduct(orange);
        basket.printContents();
    }

    private static void printSearchResults(Searchable[] results) {
        boolean found = false;
        for (int i = 0; i < results.length; i++) {
            if (results[i] != null) {
                found = true;
                System.out.println((i + 1) + ". " + results[i].getStringRepresentation());
                if (results[i] instanceof Article) {
                    System.out.println("   Текст: " + ((Article) results[i]).getText().substring(0,
                            Math.min(100, ((Article) results[i]).getText().length())));
                }
            }
        }
        if (!found) {
            System.out.println("Ничего не найдено");
        }
    }
}