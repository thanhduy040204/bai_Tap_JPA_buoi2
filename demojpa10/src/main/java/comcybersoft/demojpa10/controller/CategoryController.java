package comcybersoft.demojpa10.controller;

import comcybersoft.demojpa10.entity.Category;
import comcybersoft.demojpa10.entity.Product;
import comcybersoft.demojpa10.repository.CategoryRepository;
import comcybersoft.demojpa10.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ProductRepository productRepository;

    @PostMapping
    public Category createCategory(@RequestBody Category category){
        return categoryRepository.save(category);
    }

    @PostMapping("/{id}/products")
    public Product addProductToCategory(@PathVariable int id, @RequestBody Product product){
        Category category = categoryRepository.findById(id).orElseThrow();
        product.setCategory(category);
        return productRepository.save(product);
    }

    @GetMapping("/{id}/products")
    public List<Product> getProductsByCategory(@PathVariable int id){
        return productRepository.findByCategoryId(id);

    }
}
