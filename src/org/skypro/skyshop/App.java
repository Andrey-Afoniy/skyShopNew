package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;


public class App {
    public static void main(String[] args) {

        SimpleProduct apple = new SimpleProduct("Яблоко", 50);
        SimpleProduct banana = new SimpleProduct("Банан", 70);
        DiscountedProduct orange = new DiscountedProduct("Апельсин", 100, 20);
        DiscountedProduct milk = new DiscountedProduct("Молоко", 120, 25);
        FixPriceProduct bread = new FixPriceProduct("Хлеб");
        FixPriceProduct eggs = new FixPriceProduct("Яйца");

        ProductBasket basket = new ProductBasket();

        basket.addProduct(apple);
        basket.addProduct(banana);
        basket.addProduct(orange);
        basket.addProduct(milk);
        basket.addProduct(bread);

        basket.addProduct(eggs);

        System.out.println("Содержимое корзины:");
        basket.printContents();
        System.out.println();

        System.out.println("Общая стоимость: " + basket.getTotalPrice());

        System.out.println("Есть ли в корзине Хлеб? " + basket.containsProduct("Хлеб"));

        System.out.println("Есть ли в корзине Яйца? " + basket.containsProduct("Яйца"));

        basket.clear();

        System.out.println("Содержимое корзины после очистки:");
        basket.printContents();

        System.out.println("Общая стоимость пустой корзины: " + basket.getTotalPrice());

        System.out.println("Есть ли в пустой корзине Яблоко? " + basket.containsProduct("Яблоко"));

    }
}