package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;
import org.skypro.skyshop.search.BestResultNotFound;

import java.util.List;
import java.util.Set;

public class App {
    public static void main(String[] args) {

        System.out.println("=== Демонстрация проверок данных ===");

        try {
            SimpleProduct invalidProduct1 = new SimpleProduct("", 50);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании продукта с пустым названием: " + e.getMessage());
        }


        System.out.println("\n=== Создание корректных продуктов ===");
        SimpleProduct apple = new SimpleProduct("Яблоко", 50);
        SimpleProduct banana = new SimpleProduct("Банан", 70);
        SimpleProduct appleDuplicate = new SimpleProduct("Яблоко", 60); // Дубликат по имени
        DiscountedProduct orange = new DiscountedProduct("Апельсин", 100, 20);
        DiscountedProduct milk = new DiscountedProduct("Молоко пастеризованное", 120, 25); // Длинное название
        FixPriceProduct bread = new FixPriceProduct("Хлеб");
        FixPriceProduct eggs = new FixPriceProduct("Яйца куриные свежие"); // Длинное название


        Article appleArticle = new Article("Польза яблок для здоровья человека",
                "Яблоки содержат много витаминов и полезны для здоровья.");

        Article bananaArticle = new Article("Бананы",
                "Выбирайте бананы с желтой кожурой без темных пятен.");

        Article dairyArticle = new Article("Молочные продукты и их польза",
                "Молоко, йогурты и сыры богаты кальцием.");

        Article shortArticle = new Article("Еда",
                "Общая статья о продуктах питания.");


        SearchEngine searchEngine = new SearchEngine();


        searchEngine.add(apple);
        searchEngine.add(banana);
        searchEngine.add(appleDuplicate);
        searchEngine.add(orange);
        searchEngine.add(milk);
        searchEngine.add(bread);
        searchEngine.add(eggs);


        searchEngine.add(appleArticle);
        searchEngine.add(bananaArticle);
        searchEngine.add(dairyArticle);
        searchEngine.add(shortArticle);


        System.out.println("\n=== Тестирование устранения дубликатов ===");
        System.out.println("Попытка добавить продукт 'Яблоко' с другой ценой...");
        searchEngine.add(new SimpleProduct("Яблоко", 100)); // Не добавится
        System.out.println("Дубликаты автоматически устраняются благодаря Set");


        System.out.println("\n=== Поиск по слову 'яблоко' (отсортированный Set) ===");
        Set<Searchable> appleResults = searchEngine.search("яблоко");
        printSearchResults(appleResults);

        System.out.println("\n=== Поиск по слову 'продукт' (отсортированный Set) ===");
        Set<Searchable> productResults = searchEngine.search("продукт");
        printSearchResults(productResults);

        System.out.println("\n=== Поиск по всем элементам (пустой запрос) ===");
        Set<Searchable> allResults = searchEngine.search("");
        printSearchResults(allResults);


        System.out.println("\n=== Демонстрация сортировки по длине имени ===");
        System.out.println("Результаты отсортированы от самого длинного названия к самому короткому:");
        for (Searchable result : allResults) {
            System.out.println(" - \"" + result.getName() + "\" (длина: " + result.getName().length() + ")");
        }


        System.out.println("\n=== Демонстрация работы корзины ===");
        ProductBasket basket = new ProductBasket();

        basket.addProduct(apple);
        basket.addProduct(banana);
        basket.addProduct(orange);
        basket.addProduct(milk);

        System.out.println("Содержимое корзины:");
        basket.printContents();


        System.out.println("\n=== Поиск наиболее подходящего элемента ===");

        try {
            Searchable bestAppleMatch = searchEngine.findBestMatch("яблоко");
            System.out.println("Наиболее подходящий результат для 'яблоко': " +
                    bestAppleMatch.getStringRepresentation());

        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }


        System.out.println("\n--- Очистка корзины ---");
        basket.clear();
        System.out.println("Содержимое корзины после очистки:");
        basket.printContents();
    }

    private static void printSearchResults(Set<Searchable> results) {
        if (results.isEmpty()) {
            System.out.println("Ничего не найдено");
        } else {
            int index = 1;
            for (Searchable result : results) {
                System.out.println(index + ". " + result.getStringRepresentation());
                index++;
            }
            System.out.println("Всего найдено: " + results.size() + " результатов");
        }
    }
}