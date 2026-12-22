import model.Product;
import repository.InMemoryInventoryRepository;
import repository.InventoryRepository;
import service.InventoryService;

public class Main {
    public static void main(String[] args) {

        InventoryRepository repository =
                new InMemoryInventoryRepository();

        InventoryService inventoryService =
                new InventoryService(repository);

        Product keyboard = new Product(101, "Keyboard", 2499);

        inventoryService.addStock(keyboard.getId(), 10);

        System.out.println(
            "Available: " +
            inventoryService.isStockAvailable(101, 7)
        );

        inventoryService.reduceStock(101, 7);

        System.out.println(
            "Remaining stock: " + repository.getStock(101)
        );
    }
}