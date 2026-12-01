package service;
import model.Order;
import model.OrderStatus;
import model.OrderItem;

public class OrderService {
    
    public void addItem(Order order, OrderItem item) {
        order.addItem(item);
    }

    public double getOrderTotal(Order order) {
        return order.getTotal();
    }

    public void confirmOrder(Order order) {
        order.updateStatus(OrderStatus.CONFIRMED);
    }

    public String placeOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("No Orders to Place");
        }
        if (!order.hasItems()) {
            throw new IllegalStateException("Cannot place an empty order");
        }
        confirmOrder(order);
        return "Confirmed";
    }
}
