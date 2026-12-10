# Design Notes — Tutorial 7: Repository Refactor

**(a) Modularity:** I applied the Dependency Inversion Principle by making `ProductService.java` depend on the `ProductRepository` interface (`ProductRepository.java`), so storage now lives only in `InMemoryProductRepository.java`, and controller, service and repository are separate layers, each receiving the layer below through its constructor.

**(b) Testability:** Because `ProductService` now takes its `ProductRepository` as a constructor parameter instead of building its own `List<Product>` (as it did in Lecture 6), a plain JUnit test can write `new ProductService(fakeRepository)` with a stub or Mockito mock and test the business rules without starting Spring or touching real data.

**(c) The swap test:** Moving to a database would mean adding one new class, such as a `JdbcProductRepository` that implements `ProductRepository`, and marking it as the bean Spring should use (I tried this in task 20 with `@Primary`); `ProductService.java` and `ProductController.java` would change by zero lines, because neither class names `InMemoryProductRepository`.
