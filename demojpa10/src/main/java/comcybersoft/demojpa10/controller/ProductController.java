package comcybersoft.demojpa10.controller;

import comcybersoft.demojpa10.entity.Product;
import comcybersoft.demojpa10.repository.ProductRepository;
import comcybersoft.demojpa10.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public Product addProduct(@RequestBody Product p){
        return productService.addProduct(p);
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id){
        return productService.getProductById(id).orElseThrow(()->new RuntimeException("Product not found "+id));
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable int id,@RequestBody Product p){
        return productService.updateProduct(id,p);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id){
        productService.deleteProduct(id);
        return "Delete product with id "+id;
    }
}
