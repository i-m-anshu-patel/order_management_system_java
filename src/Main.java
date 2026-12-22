import model.Product;
import model.OrderItem;
import model.Order;
import service.OrderService;
import repository.ProductRepository;
import service.ProductService;

public class Main {
    public static void main(String[] args) throws Exception {
        Product keyboard = new Product(101, "Kayboard", 2499.00);
        Product mouse = new Product(102, "Mouse", 999.00);
        
        ProductRepository repository = new ProductRepository();
        ProductService productService = new ProductService(repository);

        productService.registerProduct(keyboard);
        productService.registerProduct(mouse);

        Product product = productService.getProduct(101);

        if (product != null) {
            System.out.println(product.getName());
            System.out.println(product.getPrice());
        }
    }
}
