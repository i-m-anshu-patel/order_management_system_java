package repository;

public interface InventoryRepository {
    
    void updateStock(int productId, int quantity);

    int getStock(int productId);

    boolean existsByProductId(int productId);
}
