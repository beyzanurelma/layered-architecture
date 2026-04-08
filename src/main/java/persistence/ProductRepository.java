package persistence;

import model.Product;
import java.util.HashMap;

public class ProductRepository {

    private HashMap<Long, Product> productMap = new HashMap<>();

    public Product findById(Long id) {
        return productMap.get(id);
    }

    public void save(Product product) {
        productMap.put(product.getId(), product);
    }

}