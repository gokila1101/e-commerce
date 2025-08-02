package e_commerce.sampleProject.repository;

import e_commerce.sampleProject.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product,Long> {
}
