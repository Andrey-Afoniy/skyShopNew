package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ProductBasket {
    private final Map<String, List<Product>> productsMap;

    public ProductBasket() {
        this.productsMap = new HashMap<>();
    }

    public void addProduct(Product product) {
        String productName = product.getName();
        productsMap.computeIfAbsent(productName, k -> new ArrayList<>()).add(product);
    }

    public int getTotalPrice() {
        return getAllProductsStream()
                .mapToInt(Product::getPrice)
                .sum();
    }

    public void printContents() {
        if (productsMap.isEmpty()) {
            System.out.println("в корзине пусто");
            return;
        }

        getAllProductsStream()
                .forEach(product -> System.out.println(product.toString()));

        System.out.printf("Итого: %d%n", getTotalPrice());
        System.out.printf("Специальных товаров: %d%n", getSpecialCount());
    }

    public boolean containsProduct(String name) {
        return productsMap.containsKey(name);
    }

    public void clear() {
        productsMap.clear();
    }

    public List<Product> removeProductsByName(String name) {
        List<Product> removedProducts = productsMap.remove(name);
        return removedProducts != null ? removedProducts : new ArrayList<>();
    }

    private long getSpecialCount() {
        return getAllProductsStream()
                .filter(Product::isSpecial)
                .count();
    }

    private Stream<Product> getAllProductsStream() {
        return productsMap.values().stream()
                .flatMap(Collection::stream);
    }
}