package models;

public class Product {
    private String productId;
    private String name;
    private int available;
    private int reserved;

    public Product(String productId, String name, int count) {
        this.productId = productId;
        this.name = name;
        this.available = count;
        this.reserved = 0;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAvailable() {
        return available;
    }

    public int getReserved() {
        return reserved;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    public void setReserved(int reserved) {
        this.reserved = reserved;
    }
}
