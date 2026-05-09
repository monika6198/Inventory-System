package models;

import enums.OrderStatus;

import java.util.List;
import java.util.Map;

public class Order {
    private String  orderId;
    //private List<OrderItem> orderItemList;
    private Map<String, Integer> items;
    private long createdAt;
    private boolean confirmed;
    //private OrderStatus orderStatus;


    public Order(String orderId, Map<String, Integer> items) {
        this.orderId = orderId;
        this.items = items;
        this.createdAt = System.currentTimeMillis();
        this.confirmed = false;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Map<String, Integer> getItems() {
        return items;
    }

    public void setItems(Map<String, Integer> items) {
        this.items = items;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public void setConfirmed(boolean confirmed) {
        this.confirmed = confirmed;
    }
}
