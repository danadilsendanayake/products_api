package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    // Depends on the interface, not on InMemoryProductRepository.
    private final ProductRepository repository;

    // Constructor injection: Spring passes in the repository bean.
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product addProduct(Product product) {
        product.setId(null); // the repository assigns the id
        return repository.save(product);
    }

    // Returns the product, or throws if no product has this id.
    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // Throws if the product does not exist, so nothing is deleted by mistake.
    public void deleteProduct(Long id) {
        findById(id);
        repository.delete(id);
    }

    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    public List<String> getAllSummaries() {
        return repository.findAll().stream()
                .map(Product::getSummary)
                .toList();
    }
}
