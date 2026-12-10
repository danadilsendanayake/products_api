package uk.ac.westminster.products_api;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
        // Seed data moved here from ProductService.
        Product ebook = save(new DigitalProduct(
                null, "Ebook", 19.99,
                "https://example.com/Ebook", 25.5));
        Product keyboard = save(new PhysicalProduct(
                null, "Keyboard", 79.99,
                0.70, "45 x 15 x 4 cm"));
        save(new BundleProduct(
                null, "Starter Bundle", 89.99,
                new ArrayList<>(List.of(ebook, keyboard))));
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(nextId++); // assign first, then put
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}
