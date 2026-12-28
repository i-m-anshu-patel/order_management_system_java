
import model.Product;
import model.Order;
import model.OrderItem;

import repository.InventoryRepository;
import repository.InMemoryInventoryRepository;

import service.InventoryService;
import service.OrderService;

public class Main {

    public static void main(String[] args) {

        // 1. Create products
        Product keyboard = new Product(101, "Keyboard", 2499.00);
        Product mouse = new Product(102, "Mouse", 999.00);

        // 2. Initialize inventory repository
        InventoryRepository inventoryRepository =
                new InMemoryInventoryRepository();

        // 3. Initialize inventory service
        InventoryService inventoryService =
                new InventoryService(inventoryRepository);

        // 4. Add initial stock
        inventoryService.addStock(keyboard.getId(), 10);
        inventoryService.addStock(mouse.getId(), 5);

        // 5. Initialize order service
        OrderService orderService =
                new OrderService(inventoryService);

        // 6. Create an order
        Order order = new Order();

        // 7. Add items to the order
        order.addItem(new OrderItem(keyboard, 2));
        order.addItem(new OrderItem(mouse, 1));

        // 8. Display order details before placement
        System.out.println("========== ORDER DETAILS ==========");
        System.out.println("Order Total: " + order.getTotal());
        System.out.println("Initial Status: " + order.getStatus());

        // 9. Place order
        System.out.println("\n========== PLACING ORDER ==========");

        try {
            orderService.placeOrder(order);

            System.out.println("Order placed successfully!");

        } catch (Exception e) {
            System.out.println("Order failed: " + e.getMessage());
        }

        // 10. Display final order status
        System.out.println("\n========== FINAL ORDER STATUS ==========");
        System.out.println("Order Status: " + order.getStatus());

        // 11. Display remaining inventory
        System.out.println("\n========== REMAINING INVENTORY ==========");
        System.out.println(
                "Keyboard Stock: " +
                inventoryRepository.getStock(101)
        );

        System.out.println(
                "Mouse Stock: " +
                inventoryRepository.getStock(102)
        );
    }
}
