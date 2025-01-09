package simplon.co.backend.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import simplon.co.backend.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID>{
    
}
