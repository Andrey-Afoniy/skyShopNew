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
        // Создаем корректные продукты разных типов
        System.out.println("=== Создание корректных продуктов ===");
        SimpleProduct apple = new SimpleProduct("Яблоко", 50);
        SimpleProduct banana = new SimpleProduct("Банан", 70);
        SimpleProduct appleDuplicate = new SimpleProduct("Яблоко", 60); // Дубликат по имени
        DiscountedProduct orange = new DiscountedProduct("Апельсин", 100, 20);
        DiscountedProduct milk = new DiscountedProduct("Молоко пастеризованное", 120, 25);
        FixPriceProduct bread = new FixPriceProduct("Хлеб");
        FixPriceProduct eggs = new FixPriceProduct("Яйца куриные свежие");

        // Создаем статьи с разной длиной названий для тестирования сортировки
        Article appleArticle = new Article("Польза яблок для здоровья человека",
                "Яблоки содержат много витаминов и полезны для здоровья.");

        Article bananaArticle = new Article("Бананы",
                "Выбирайте бананы с желтой кожурой без темных пятен.");

        Article dairyArticle = new Article("Молочные продукты и их польза",
                "Молоко, йогурты и сыры богаты кальцием.");

        Article shortArticle = new Article("Еда",
                "Общая статья о продуктах питания.");

        // Создаем поисковый движок
        SearchEngine searchEngine = new SearchEngine();

        // Добавляем товары в поисковый движок
        searchEngine.add(apple);
        searchEngine.add(banana);
        searchEngine.add(appleDuplicate); // Не добавится из-за дубликата имени
        searchEngine.add(orange);
        searchEngine.add(milk);
        searchEngine.add(bread);
        searchEngine.add(eggs);

        // Добавляем статьи в поисковый движок
        searchEngine.add(appleArticle);
        searchEngine.add(bananaArticle);
        searchEngine.add(dairyArticle);
        searchEngine.add(shortArticle);

        // Демонстрация работы с дубликатами
        System.out.println("\n=== Тестирование устранения дубликатов ===");
        System.out.println("Попытка добавить продукт 'Яблоко' с другой ценой...");
        searchEngine.add(new SimpleProduct("Яблоко", 100)); // Не добавится
        System.out.println("Дубликаты автоматически устраняются благодаря Set");

        // Демонстрация измененного поиска с Stream API
        System.out.println("\n=== Поиск по слову 'яблоко' (Stream API) ===");
        Set<Searchable> appleResults = searchEngine.search("яблоко");
        printSearchResults(appleResults);

        System.out.println("\n=== Поиск по слову 'продукт' (Stream API) ===");
        Set<Searchable> productResults = searchEngine.search("продукт");
        printSearchResults(productResults);

        System.out.println("\n=== Поиск по всем элементам (пустой запрос) ===");
        Set<Searchable> allResults = searchEngine.search("");
        printSearchResults(allResults);

        // Демонстрация сортировки по длине имени
        System.out.println("\n=== Демонстрация сортировки по длине имени ===");
        System.out.println("Результаты отсортированы от самого длинного названия к самому короткому:");
        allResults.forEach(result ->
                System.out.println(" - \"" + result.getName() + "\" (длина: " + result.getName().length() + ")"));

        // Демонстрация работы корзины с Stream API
        System.out.println("\n=== Демонстрация работы корзины с Stream API ===");
        ProductBasket basket = new ProductBasket();

        basket.addProduct(apple);
        basket.addProduct(banana);
        basket.addProduct(orange);
        basket.addProduct(milk);
        basket.addProduct(new SimpleProduct("Яблоко", 55)); // Второе яблоко

        System.out.println("Содержимое корзины:");
        basket.printContents();

        // Демонстрация удаления продуктов
        System.out.println("\n--- Удаление продукта 'Яблоко' ---");
        List<Product> removedProducts = basket.removeProductsByName("Яблоко");
        System.out.println("Удаленные продукты:");
        if (removedProducts.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            removedProducts.forEach(removed ->
                    System.out.println(" - " + removed.getName() + ": " + removed.getPrice()));
        }

        System.out.println("\nСодержимое корзины после удаления яблок:");
        basket.printContents();

        // Демонстрация поиска наиболее подходящего элемента
        System.out.println("\n=== Поиск наиболее подходящего элемента ===");

        try {
            Searchable bestAppleMatch = searchEngine.findBestMatch("яблоко");
            System.out.println("Наиболее подходящий результат для 'яблоко': " +
                    bestAppleMatch.getStringRepresentation());

        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Демонстрация очистки корзины
        System.out.println("\n--- Очистка корзины ---");
        basket.clear();
        System.out.println("Содержимое корзины после очистки:");
        basket.printContents();
    }

    private static void printSearchResults(Set<Searchable> results) {
        if (results.isEmpty()) {
            System.out.println("Ничего не найдено");
        } else {
            final int[] index = {1};
            results.forEach(result -> {
                System.out.println(index[0] + ". " + result.getStringRepresentation());
                index[0]++;
            });
            System.out.println("Всего найдено: " + results.size() + " результатов");
        }
    }
}