import repository.InventoryRepository;
import service.InventoryService;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        InventoryRepository repository = new InventoryRepository();
        InventoryService service = new InventoryService(repository);

        //order workflow test
        service.createProduct("p1", "iPhone", 5);
        System.out.println("Initial Inventory : " + service.getInventory("p1"));

        Map<String, Integer> items1 = new HashMap<>();
        items1.put("p1", 2);

        String order1 = service.createOrder(items1);
        System.out.println("Inventory after reservation : " + service.getInventory("p1"));

        Thread.sleep(2000);
        service.confirmOrder(order1);

        System.out.println("Inventory after confirmation : " + service.getInventory("p1"));

        //timeout test
        Map<String, Integer> items2 = new HashMap<>();
        items2.put("p1", 2);
        String order2 = service.createOrder(items2);
        System.out.println("Inventory after second reservation : " + service.getInventory("p1"));

        //don't confirm -> let it expire
        Thread.sleep(15000);
        System.out.println("Inventory after timeout : " + service.getInventory("p1"));

        //concurrency
        Runnable task = () -> {
            try {
                Map<String, Integer> items = new HashMap<>();
                items.put("p1", 2);
                String orderId = service.createOrder(items);
                Thread.sleep(1000);
                service.confirmOrder(orderId);
            } catch (Exception e) {
                System.out.println("Failed : " + e.getMessage());
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final Inventory : " +service.getInventory("p1"));

    }
}