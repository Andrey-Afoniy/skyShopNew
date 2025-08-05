package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;

public class App {
    public static void main(String[] args) {

        Product apple = new Product("Яблоко", 50);
        Product banana = new Product("Банан", 70);
        Product orange = new Product("Апельсин", 80);
        Product milk = new Product("Молоко", 90);
        Product bread = new Product("Хлеб", 40);
        Product eggs = new Product("Яйца", 120);

        ProductBasket basket = new ProductBasket();

        basket.addProduct(apple);
        basket.addProduct(banana);
        basket.addProduct(orange);
        basket.addProduct(milk);
        basket.addProduct(bread);

        basket.addProduct(eggs); // Должно вывести сообщение об ошибке

        System.out.println("Содержимое корзины:");
        basket.printContents();

        System.out.println("Общая стоимость: " + basket.getTotalPrice());

        System.out.println("Есть ли в корзине Банан? " + basket.containsProduct("Банан"));

        System.out.println("Есть ли в корзине Яйца? " + basket.containsProduct("Яйца"));

        basket.clear();

        System.out.println("Содержимое корзины после очистки:");
        basket.printContents();

        System.out.println("Общая стоимость пустой корзины: " + basket.getTotalPrice());

        System.out.println("Есть ли в пустой корзине Яблоко? " + basket.containsProduct("Яблоко"));

    }
}