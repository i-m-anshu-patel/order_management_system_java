package repository;

import model.Product;
import java.util.HashMap;
import java.util.Map;

public class ProductRepository {
    private final Map<Integer, Product> products = new HashMap<>();

    public void save(Product product) {
        products.put(product.getId(), product);
    }

    public Product findById(int id) {
        return products.get(id);
    }

    public boolean existsById(int id) {
        return products.containsKey(id);
    }
}