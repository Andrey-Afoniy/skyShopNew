package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;
import org.skypro.skyshop.search.BestResultNotFound;

public class App {
    public static void main(String[] args) {

        System.out.println("=== Демонстрация проверок данных ===");

        try {
            SimpleProduct invalidProduct1 = new SimpleProduct("", 50);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании продукта с пустым названием: " + e.getMessage());
        }

        try {
            SimpleProduct invalidProduct2 = new SimpleProduct("   ", 50);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании продукта с названием из пробелов: " + e.getMessage());
        }

        try {
            SimpleProduct invalidProduct3 = new SimpleProduct("Яблоко", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании продукта с нулевой ценой: " + e.getMessage());
        }

        try {
            SimpleProduct invalidProduct4 = new SimpleProduct("Яблоко", -10);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании продукта с отрицательной ценой: " + e.getMessage());
        }

        try {
            DiscountedProduct invalidProduct5 = new DiscountedProduct("Товар", 100, -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании продукта с отрицательной скидкой: " + e.getMessage());
        }

        try {
            DiscountedProduct invalidProduct6 = new DiscountedProduct("Товар", 100, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании продукта со скидкой больше 100%: " + e.getMessage());
        }


        System.out.println("\n=== Создание корректных продуктов ===");
        SimpleProduct apple = new SimpleProduct("Яблоко", 50);
        SimpleProduct banana = new SimpleProduct("Банан", 70);
        DiscountedProduct orange = new DiscountedProduct("Апельсин", 100, 20);
        DiscountedProduct milk = new DiscountedProduct("Молоко", 120, 25);
        FixPriceProduct bread = new FixPriceProduct("Хлеб");
        FixPriceProduct eggs = new FixPriceProduct("Яйца");


        Article appleArticle = new Article("Польза яблок",
                "Яблоки содержат много витаминов и полезны для здоровья. Яблоки богаты клетчаткой и антиоксидантами.");

        Article bananaArticle = new Article("Как выбрать бананы",
                "Выбирайте бананы с желтой кожурой без темных пятен. Зеленые бананы еще не дозрели.");

        Article dairyArticle = new Article("Молочные продукты",
                "Молоко, йогурты и сыры богаты кальцием и важны для здоровья костей. Молоко особенно полезно.");


        SearchEngine searchEngine = new SearchEngine(20);


        searchEngine.add(apple);
        searchEngine.add(banana);
        searchEngine.add(orange);
        searchEngine.add(milk);
        searchEngine.add(bread);
        searchEngine.add(eggs);


        searchEngine.add(appleArticle);
        searchEngine.add(bananaArticle);
        searchEngine.add(dairyArticle);


        System.out.println("\n=== Обычный поиск по слову 'яблоко' ===");
        Searchable[] appleResults = searchEngine.search("яблоко");
        printSearchResults(appleResults);

        // Демонстрация нового метода поиска наиболее подходящего элемента
        System.out.println("\n=== Поиск наиболее подходящего элемента ===");

        try {

            Searchable bestAppleMatch = searchEngine.findBestMatch("яблоко");
            System.out.println("Наиболее подходящий результат для 'яблоко': " +
                    bestAppleMatch.getStringRepresentation());

            Searchable bestMilkMatch = searchEngine.findBestMatch("молоко");
            System.out.println("Наиболее подходящий результат для 'молоко': " +
                    bestMilkMatch.getStringRepresentation());

        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка в запросе: " + e.getMessage());
        }


        try {
            Searchable bestComputerMatch = searchEngine.findBestMatch("компьютер");
            System.out.println("Наиболее подходящий результат для 'компьютер': " +
                    bestComputerMatch.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка при поиске 'компьютер': " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка в запросе: " + e.getMessage());
        }


        try {
            Searchable emptyQueryMatch = searchEngine.findBestMatch("");
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка при пустом запросе: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при пустом запросе: " + e.getMessage());
        }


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
            }
        }
        if (!found) {
            System.out.println("Ничего не найдено");
        }
    }
}