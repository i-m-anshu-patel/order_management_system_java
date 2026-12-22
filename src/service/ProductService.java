package service;
import model.Product;
import repository.ProductRepository;

public class ProductService {
    
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void registerProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        if (productRepository.existsById(product.getId())) {
            throw new IllegalArgumentException(
                "Product already exists with ID: " + product.getId()
            );
        }
        productRepository.save(product);
    }

    public Product getProduct(int id) {
        Product product = productRepository.findById(id);

        if (product == null) {
            throw new IllegalArgumentException(
                "Product not found with ID: " + id
            );
        }
        return product;
    }

}
