package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;   // fake repository made by Mockito

    @InjectMocks
    private ProductService service;         // real service, given the fake through its constructor

    private final Product ebook =
            new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    private final Product monitor =
            new PhysicalProduct(2L, "Monitor", 249.99, 5.4, "60x40");

    @Test
    void shouldReturnAllProducts() {
        when(repository.findAll()).thenReturn(List.of(ebook, monitor));

        List<Product> result = service.getAllProducts();

        assertEquals(2, result.size());
        assertEquals("E-book", result.get(0).getName());
    }

    @Test
    void shouldReturnProductById() {
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        Product result = service.findById(1L);

        assertEquals("E-book", result.getName());
        assertEquals(9.99, result.getPrice(), 0.001);
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,
                () -> service.findById(99L));
    }

    @Test
    void shouldSaveNewProduct() {
        Product notes = new DigitalProduct(50L, "Course notes", 4.99, "/dl/2", 1.1);
        when(repository.save(any(Product.class))).thenReturn(notes);

        Product result = service.addProduct(notes);

        assertSame(notes, result);
        assertNull(notes.getId());          // service clears the id so the repository assigns one
        verify(repository).save(notes);
    }

    @Test
    void shouldDeleteProductWhenItExists() {
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        service.deleteProduct(1L);

        verify(repository).delete(1L);
    }

    @Test
    void shouldNotDeleteWhenProductDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,
                () -> service.deleteProduct(99L));

        verify(repository, never()).delete(any());
    }

    @Test
    void shouldFindProductsByName() {
        when(repository.findAll()).thenReturn(List.of(ebook, monitor));

        List<Product> result = service.findByName("Mon");

        assertEquals(1, result.size());
        assertEquals("Monitor", result.get(0).getName());
    }

    @Test
    void shouldReturnSummaryForEveryProduct() {
        when(repository.findAll()).thenReturn(List.of(ebook, monitor));

        List<String> result = service.getAllSummaries();

        assertEquals(List.of("Digital: E-book | Download: /dl/1",
                "Physical: Monitor | Weight: 5.4 kg | Ships at £249.99"), result);
    }
}
