import business.OrderService;
import model.Product;
import persistence.ProductRepository;
import presentation.OrderController;

public class Main {

    public static void main(String[] args) {

        // 1. Create repository
        ProductRepository productRepository = new ProductRepository();

        // Test data
        productRepository.save(new Product(1L, "Laptop", 10));

        // 2. Create service
        OrderService orderService = new OrderService(productRepository);

        // 3. Create controller
        OrderController controller = new OrderController(orderService);

        // 4. Test
        controller.handleUserRequest(1L, 3);  // başarılı
        controller.handleUserRequest(1L, 20); // hata (stok yok)
    }
}
