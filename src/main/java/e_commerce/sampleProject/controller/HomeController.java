package e_commerce.sampleProject.controller;

import e_commerce.sampleProject.model.Product;
import e_commerce.sampleProject.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class HomeController {

    ProductService productServ;

    public HomeController(ProductService productServ){
            this.productServ= productServ;
    }
    @GetMapping("/")
    public String hello(){
        return "hello";
    }
    @PostMapping("/saveProduct")
    public ResponseEntity<Product> productEntry(@RequestBody Product prod){

        return new ResponseEntity<>(productServ.saveProduct(prod), HttpStatus.CREATED);
    }
    @GetMapping("/getProduct/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable long id){
        try{
            return new ResponseEntity<>(productServ.getProductById(id),HttpStatus.OK);
        }
        catch(RuntimeException runtimeException){
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/updateProduct/{id}")
    public ResponseEntity<Product> updateProductById(@PathVariable long id ,@RequestBody Product prod){
        try {
            Product prod1 = new Product();
            prod1.setProdName(prod.getProdName());
            prod1.setDesc(prod.getDesc());
            prod1.setPrice(prod.getPrice());
            prod1.setAvailable(prod.isAvailable());
            return new ResponseEntity<>(prod1,HttpStatus.OK);
        }catch(RuntimeException runtimeException){
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }
}}
