package simplon.co.backend.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import simplon.co.backend.entity.Product;
import simplon.co.backend.repository.ProductRepository;

@Service
public class ProductService {


    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(UUID id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product createProduct(Product product) {
        Product savedProduct = productRepository.save(product);
        return savedProduct;
    }

}



