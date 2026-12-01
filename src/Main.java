import model.Product;
import model.OrderItem;
import model.Order;
import service.OrderService;
import repository.ProductRepository;

public class Main {
    public static void main(String[] args) throws Exception {
        Product keyboard = new Product(101, "Kayboard", 2499.00);
        Product mouse = new Product(102, "Mouse", 999.00);
        
        ProductRepository repository = new ProductRepository();

        repository.save(keyboard);
        repository.save(mouse);

        Product product = repository.findById(101);

        if (product != null) {
            System.out.println(product.getName());
            System.out.println(product.getPrice());
        }

        System.out.println(repository.existsById(102));
    }
}
