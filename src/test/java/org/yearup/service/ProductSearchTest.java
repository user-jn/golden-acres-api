package org.yearup.service;


import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ProductSearchTest {
    @Test
    void search_shouldReturnAllProducts()
    {

        // arrange: create mock repository
        ProductRepository repository = mock(ProductRepository.class);
        ProductService service = new ProductService(repository);

        // Create a featured product
        Product bananas = new Product();
        bananas.setName("Organic Bananas");
        bananas.setFeatured(true);

        // Create a non-featured product
        Product spinach = new Product();
        spinach.setName("Fresh Spinach");
        spinach.setFeatured(false);


        // Simulate retrieving both products from the database
        when(repository.findAll())
                .thenReturn(List.of(bananas, spinach));

        // Act: search without any filters
        List<Product> actual = service.search(null, null, null, null);

        // Assert: both products should be returned
        assertEquals(2, actual.size());

    }
}
