package e_commerce.sampleProject.service;

import e_commerce.sampleProject.model.Product;
import e_commerce.sampleProject.repository.ProductRepo;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    ProductRepo prodRep;

    public ProductService (ProductRepo prodRep){
        this.prodRep=prodRep;
    }
    public Product saveProduct(Product prod) {
        return prodRep.save(prod);
    }

    public Product getProductById(long id) {
        return prodRep.findById(id).orElseThrow(()->new RuntimeException("product not found"));
    }
}
