package uk.ac.westminster.products_api;

import java.util.List;
import java.util.Optional;

// The contract for storing products. No annotation, no fields, no bodies.
// ProductService depends on this interface, never on an implementation.
public interface ProductRepository {
    List<Product> findAll();
    Optional<Product> findById(Long id);
    Product save(Product product);
    void delete(Long id);
}
