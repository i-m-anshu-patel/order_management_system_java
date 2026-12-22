package repository;
import java.util.Map;
import java.util.HashMap;

public class InMemoryInventoryRepository implements InventoryRepository{
    
    private final Map<Integer, Integer> inventory = new HashMap<>();

    @Override
    public void updateStock(int productId, int quantity) {
        inventory.put(productId, quantity);
    }

    @Override
    public int getStock(int productId) {
        return inventory.getOrDefault(productId, 0);
    }

    @Override
    public boolean existsByProductId(int productId) {
        return inventory.containsKey(productId);
    }
}
