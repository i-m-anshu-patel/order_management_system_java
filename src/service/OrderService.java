package service;
import model.Order;
import model.OrderStatus;
import model.OrderItem;
import java.util.List;
import java.util.ArrayList;

public class OrderService {
    
    private final InventoryService inventoryService;

    public OrderService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }
    public void addItem(Order order, OrderItem item) {
        order.addItem(item);
    }

    public double getOrderTotal(Order order) {
        return order.getTotal();
    }

    public void confirmOrder(Order order) {
        order.updateStatus(OrderStatus.CONFIRMED);
    }

    public void placeOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("No Orders to Place");
        }
        if (!order.hasItems()) {
            throw new IllegalStateException("Cannot place an empty order");
        }
        if (order.getStatus() != OrderStatus.CREATED) {
            throw new IllegalStateException("Only CREATED orders can be placed");
        }

        for (OrderItem item : order.getItems()) {
            int productId = item.getProduct().getId();
            int quantity = item.getQuantity();

            if (!inventoryService.isStockAvailable(productId, quantity)) {
                throw new IllegalStateException(
                    "Insufficient stock for " +
                    item.getProduct().getName()
                );
            }
        }

        List<OrderItem> deductedItems = new ArrayList<>();
        try {
             for (OrderItem item : order.getItems()) {
                inventoryService.reduceStock(
                    item.getProduct().getId(),
                    item.getQuantity()
                );
                deductedItems.add(item);
             }
             order.updateStatus(OrderStatus.CONFIRMED);
        } catch (RuntimeException e) {
            for (OrderItem item : deductedItems) {
                inventoryService.addStock(
                    item.getProduct().getId(),
                    item.getQuantity()
                );
                throw e;
             }
        }
       
        order.updateStatus(OrderStatus.CONFIRMED);
    }
}
