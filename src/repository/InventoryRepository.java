package repository;

import models.Order;
import models.Product;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InventoryRepository {
    private final Map<String, Product> products = new ConcurrentHashMap<>();
    private final Map<String, Order> orders = new ConcurrentHashMap<>();

    public Map<String, Product> getProducts() {
        return products;
    }

    public Map<String, Order> getOrders() {
        return orders;
    }
}
