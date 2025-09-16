package comcybersoft.demojpa10.service;

import comcybersoft.demojpa10.entity.Product;
import comcybersoft.demojpa10.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public Product addProduct(Product p){
        return productRepository.save(p);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    public Optional<Product> getProductById(int id){
        return productRepository.findById(id);
    }
    public Product updateProduct(int id , Product newProduct){
        return productRepository.findById(id).map(p -> {
            p.setName(newProduct.getName());
            p.setPrice(newProduct.getPrice());
            p.setDescription(newProduct.getDescription());
            return productRepository.save(p);
        }).orElseThrow(() -> new RuntimeException("Product not found "+id));
    }

    public void deleteProduct(int id){
        productRepository.deleteById(id);
    }
}
