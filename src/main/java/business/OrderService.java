package business;

import model.Product;
import persistence.ProductRepository;

public class OrderService {

    private ProductRepository productRepository;

    public OrderService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void placeOrder(Long productId, int quantity) throws Exception {
        Product product = productRepository.findById(productId);

        if (product == null) {
            throw new Exception("Product not found!");
        }

        if (product.getStock() < quantity) {
            throw new Exception("Not enough stock!");
        }

        product.setStock(product.getStock() - quantity);

        productRepository.save(product);
    }
}
