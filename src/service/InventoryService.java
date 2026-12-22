package service;
import repository.InventoryRepository;

public class InventoryService {
    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public void addStock(int productId, int quantity) {
        if (productId <= 0) {
            throw new IllegalArgumentException("Invalid product ID");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        int currentStock = inventoryRepository.getStock(productId);

        inventoryRepository.updateStock(
            productId,
            currentStock + quantity
        );
    }

    public boolean isStockAvailable(int productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        return inventoryRepository.existsByProductId(productId) &&
        inventoryRepository.getStock(productId) >= quantity;
    }

    public void reduceStock(int productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        if (!isStockAvailable(productId, quantity)) {
            throw new IllegalStateException("Insufficient inventory");
        }

        int currentStock = inventoryRepository.getStock(productId);

        inventoryRepository.updateStock(
            productId,
            currentStock - quantity
        );
    }
}
