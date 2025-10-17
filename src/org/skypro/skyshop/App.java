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
import java.util.Map;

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

        System.out.println("\n=== Создание корректных продуктов ===");
        SimpleProduct apple = new SimpleProduct("Яблоко", 50);
        SimpleProduct banana = new SimpleProduct("Банан", 70);
        SimpleProduct apple2 = new SimpleProduct("Яблоко", 60); // Второе яблоко с другой ценой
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

        SearchEngine searchEngine = new SearchEngine();

        searchEngine.add(apple);
        searchEngine.add(banana);
        searchEngine.add(apple2);
        searchEngine.add(orange);
        searchEngine.add(milk);
        searchEngine.add(bread);
        searchEngine.add(eggs);

        searchEngine.add(appleArticle);
        searchEngine.add(bananaArticle);
        searchEngine.add(dairyArticle);

        System.out.println("\n=== Поиск по слову 'яблоко' (отсортированная Map) ===");
        Map<String, Searchable> appleResults = searchEngine.search("яблоко");
        printSearchResults(appleResults);

        System.out.println("\n=== Поиск по слову 'молоко' (отсортированная Map) ===");
        Map<String, Searchable> milkResults = searchEngine.search("молоко");
        printSearchResults(milkResults);

        System.out.println("\n=== Поиск по слову 'банан' (отсортированная Map) ===");
        Map<String, Searchable> bananaResults = searchEngine.search("банан");
        printSearchResults(bananaResults);

        System.out.println("\n=== Демонстрация работы корзины с удалением ===");
        ProductBasket basket = new ProductBasket();

        basket.addProduct(apple);
        basket.addProduct(banana);
        basket.addProduct(apple2);
        basket.addProduct(orange);
        basket.addProduct(milk);

        System.out.println("Содержимое корзины до удаления:");
        basket.printContents();

        System.out.println("\n--- Удаление продукта 'Яблоко' ---");
        List<Product> removedProducts = basket.removeProductsByName("Яблоко");
        System.out.println("Удаленные продукты:");
        if (removedProducts.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            for (Product removed : removedProducts) {
                System.out.println(" - " + removed.getName() + ": " + removed.getPrice());
            }
        }

        System.out.println("\nСодержимое корзины после удаления яблок:");
        basket.printContents();

        System.out.println("\n--- Удаление несуществующего продукта 'Ананас' ---");
        List<Product> removedNonExistent = basket.removeProductsByName("Ананас");
        System.out.println("Удаленные продукты:");
        if (removedNonExistent.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            for (Product removed : removedNonExistent) {
                System.out.println(" - " + removed.getName() + ": " + removed.getPrice());
            }
        }

        System.out.println("\nСодержимое корзины после попытки удаления ананаса:");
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

    private static void printSearchResults(Map<String, Searchable> results) {
        if (results.isEmpty()) {
            System.out.println("Ничего не найдено");
        } else {
            int index = 1;
            for (Map.Entry<String, Searchable> entry : results.entrySet()) {
                Searchable result = entry.getValue();
                System.out.println(index + ". " + result.getStringRepresentation());
                index++;
            }
            System.out.println("Всего найдено: " + results.size() + " результатов");
        }
    }
}