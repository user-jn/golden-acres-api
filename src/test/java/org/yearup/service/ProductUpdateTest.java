package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

public class ProductUpdateTest {
    @Test
    void update_shouldSaveNewStock()
    {

        // arrange: create mock repository

        ProductRepository repository = mock(ProductRepository.class);

        ProductService service = new ProductService(repository);


        // original product in the database
        Product existing = new Product();
        existing.setProductId(1);
        existing.setName("Organic Bananas");
        existing.setStock(100);

        // new information submitted by the administrator
        Product updated = new Product();
        updated.setName("Organic Bananas");
        updated.setStock(77);

        // simulate retrieving the original product
        when(repository.findById(1))
                .thenReturn(Optional.of(existing));

        // simulate saving the updated product
        when(repository.save(existing))
                .thenReturn(existing);

        // act: update the product
        Product actual = service.update(1, updated);

        // assert: verify the product ID and stock
        assertEquals(1, actual.getProductId());
        assertEquals(77, actual.getStock());

        // verify that the repository saved the product
        verify(repository).save(existing);
    }

}
