package simplon.co.backend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import simplon.co.backend.entity.Product;
import simplon.co.backend.service.ProductService;

@Configuration
public class ProductInitializer {
    
    @Bean
    CommandLineRunner initializeProducts(ProductService productService){
        return args -> {
            Product product1 = productService.createProduct(new  Product(null, "Shampoing", "Curly hair", "Shampoing clarifiant pour des boucles plus saines"));
            Product product2 = productService.createProduct(new Product(null, "Après-shampoing", "Curly hair", "Après-shampoing nourrissant pour des boucles hydratées et définies"));
            Product product3 = productService.createProduct(new Product(null, "Gel coiffant", "Curly hair", "Gel léger pour une tenue naturelle et sans résidus"));

            System.out.println("Product initialized:");
            System.out.println("ID: " + product1.getId() + ", Name: " + product1.getName());
            System.out.println("ID: " + product3.getId() + ", Name: " + product3.getName());
            System.out.println("ID: " + product2.getId() + ", Name: " + product2.getName());

        };
    }
}
