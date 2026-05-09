package service;

import exceptions.InsufficientInventoryException;
import models.Order;
import models.Product;
import repository.InventoryRepository;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class InventoryService {
    private InventoryRepository inventoryRepository;

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    private final long TIMEOUT = 10 * 1000;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    //create product
    public synchronized void createProduct (String productId, String name, int count) {
        inventoryRepository.getProducts().put(productId, new Product(productId, name, count));
    }

    //get inventory
    public int getInventory(String productId) {
        Product p = inventoryRepository.getProducts().get(productId);
        return p == null ? 0 : p.getAvailable();
    }

    public synchronized String createOrder(Map<String, Integer> items) {

        for(Map.Entry<String, Integer> entry : items.entrySet()) {
            Product p = inventoryRepository.getProducts().get(entry.getKey());
            if (p == null || p.getAvailable() < entry.getValue()) {
                //throw new RuntimeException("Insufficient inventory for " + entry.getKey());
                throw new InsufficientInventoryException("Insufficient inventory for " + entry.getKey());
            }
        }

        for(Map.Entry<String, Integer> entry : items.entrySet()) {
            Product p = inventoryRepository.getProducts().get(entry.getKey());
            p.setAvailable(p.getAvailable() - entry.getValue());
            p.setReserved(p.getReserved() + entry.getValue());
        }

        String orderId = UUID.randomUUID().toString();
        Order order = new Order(orderId, items);
        inventoryRepository.getOrders().put(orderId, order);

        scheduler.schedule(() -> releaseOrder(orderId), TIMEOUT, TimeUnit.MILLISECONDS);
        System.out.println("Order created : " + orderId);
        return orderId;
    }

    public synchronized void confirmOrder(String orderId) {
        Order order = inventoryRepository.getOrders().get(orderId);
        if (order == null || order.isConfirmed()) return;

        for(Map.Entry<String, Integer> entry : order.getItems().entrySet()) {
            Product p = inventoryRepository.getProducts().get(entry.getKey());
            p.setReserved(p.getReserved() - entry.getValue());
        }
        order.setConfirmed(true);
        System.out.println("Order Confirmed : " + orderId);
    }

    private synchronized void releaseOrder (String orderId) {
        Order order = inventoryRepository.getOrders().get(orderId);
        if (order == null || order.isConfirmed()) return;

        for(Map.Entry<String, Integer> entry : order.getItems().entrySet()) {
            Product p = inventoryRepository.getProducts().get(entry.getKey());
            p.setReserved(p.getReserved() - entry.getValue());
            p.setAvailable(p.getAvailable() + entry.getValue());
        }
        inventoryRepository.getOrders().remove(orderId);
        System.out.println("Order expired and released : " + orderId);
    }
}
