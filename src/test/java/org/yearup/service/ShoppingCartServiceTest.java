package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.ShoppingCartRepository;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ShoppingCartServiceTest {
    @Test
    void getByUserId_shouldReturnEmptyCart() {
        // arrange
        ShoppingCartRepository repository =
                mock(ShoppingCartRepository.class);

        ProductService productService =
                mock(ProductService.class);

        ShoppingCartService service =
                new ShoppingCartService(repository, productService);

        // simulate a customer with no cart items
        when(repository.findByUserId(4)).thenReturn(List.of());

        // act
        ShoppingCart actual = service.getByUserId(4);


        // assert
        assertNotNull(actual);
        assertTrue(actual.getItems().isEmpty());
        assertEquals(BigDecimal.ZERO, actual.getTotal());

        verify(repository).findByUserId(4);

    }

    @Test
    void getByUserId_shouldReturnProductsAndTotal()
    {
        // arrange
        ShoppingCartRepository repository =
                mock(ShoppingCartRepository.class);

        ProductService productService =
                mock(ProductService.class);

        ShoppingCartService service =
                new ShoppingCartService(repository, productService);

        // create sample database cart item
        CartItem cartItem = new CartItem();
        cartItem.setUserId(4);
        cartItem.setProductId(1);
        cartItem.setQuantity(2);

        // create the corresponding product
        Product bananas = new Product();
        bananas.setProductId(1);
        bananas.setName("Organic Bananas");
        bananas.setPrice(new BigDecimal("3.99"));

        // simulate retrieving the cart and the product
        when(repository.findByUserId(4))
                .thenReturn(List.of(cartItem));

        when(productService.getById(1))
                .thenReturn(bananas);

        // act
        ShoppingCart actual = service.getByUserId(4);

        // assert
        assertNotNull(actual);
        assertEquals(1, actual.getItems().size());
        assertEquals(2, actual.get(1).getQuantity());

        assertEquals("Organic Bananas",
                actual.get(1).getProduct().getName());

        assertEquals(new BigDecimal("7.98"),
                actual.getTotal());

        verify(repository).findByUserId(4);
        verify(productService).getById(1);


    }
}
