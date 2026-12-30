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

    // adding shopping cart functionality tests
    // test - add a new product

    @Test
    void addProduct_shouldCreateNewCartItem()
    {
        // arrange
        ShoppingCartRepository repository =
                mock(ShoppingCartRepository.class);

        ProductService productService =
                mock(ProductService.class);

        ShoppingCartService service =
                new ShoppingCartService(repository, productService);

        Product bananas = new Product();
        bananas.setProductId(1);

        when(productService.getById(1))
                .thenReturn(bananas);

        // product is not already in the customer's cart
        when(repository.findByUserIdAndProductId(4, 1))
                .thenReturn(null);

        // act
        boolean actual = service.addProduct(4, 1);

        // assert
        assertTrue(actual);

        // interesting code - argThat() lets us verify that the object being saved contains the correct user ID, product ID, and quantity.
        verify(repository).save(argThat(item ->
                item.getUserId() == 4 &&
                        item.getProductId() == 1 &&
                        item.getQuantity() == 1));

    }

    // test - increase the quantity
    @Test
    void addProduct_shouldIncreaseExistingQuantity()
    {
        // arrange
        ShoppingCartRepository repository =
                mock(ShoppingCartRepository.class);

        ProductService productService =
                mock(ProductService.class);

        ShoppingCartService service =
                new ShoppingCartService(repository, productService);

        Product bananas = new Product();
        bananas.setProductId(1);

        CartItem existing = new CartItem();
        existing.setCartItemId(1);
        existing.setUserId(4);
        existing.setProductId(1);
        existing.setQuantity(1);

        when(productService.getById(1))
                .thenReturn(bananas);

        when(repository.findByUserIdAndProductId(4, 1))
                .thenReturn(existing);

        // act
        boolean actual = service.addProduct(4, 1);

        // assert
        assertTrue(actual);
        assertEquals(2, existing.getQuantity());

        verify(repository).save(existing);
    }

    // test - reject and invalid input
    @Test
    void addProduct_shouldRejectNonexistentProduct()
    {
        // arrange
        ShoppingCartRepository repository =
                mock(ShoppingCartRepository.class);

        ProductService productService =
                mock(ProductService.class);

        ShoppingCartService service =
                new ShoppingCartService(repository, productService);

        when(productService.getById(9999))
                .thenReturn(null);

        // act
        boolean actual = service.addProduct(4, 9999);

        // assert
        assertFalse(actual);

        // also nothing should be saved
        verify(repository, never()).save(any(CartItem.class));
    }

    // new tests for shopping cart
    // test 1 - update quantity
    @Test
    void updateQuantity_shouldUpdateExistingItem()
    {
        // arrange
        ShoppingCartRepository repository =
                mock(ShoppingCartRepository.class);

        ProductService productService =
                mock(ProductService.class);

        ShoppingCartService service =
                new ShoppingCartService(repository, productService);

        CartItem existing = new CartItem();
        existing.setUserId(4);
        existing.setProductId(1);
        existing.setQuantity(2);

        when(repository.findByUserIdAndProductId(4, 1))
                .thenReturn(existing);

        // act
        boolean actual = service.updateQuantity(4, 1, 5);


        // assert
        assertTrue(actual);
        assertEquals(5, existing.getQuantity());

        verify(repository).save(existing);
    }


    // test 2 - reject a missing cart item
    @Test
    void updateQuantity_shouldRejectMissingCartItem()
    {
        // arrange
        ShoppingCartRepository repository =
                mock(ShoppingCartRepository.class);

        ProductService productService =
                mock(ProductService.class);

        ShoppingCartService service =
                new ShoppingCartService(repository, productService);

        when(repository.findByUserIdAndProductId(4, 1))
                .thenReturn(null);

        // act
        boolean actual = service.updateQuantity(4, 1, 5);


        // assert
        assertFalse(actual);

        verify(repository).findByUserIdAndProductId(4, 1);
        verify(repository, never()).save(any(CartItem.class));

    }

    // test 3 - reject invalid quantities
    @Test
    void updateQuantity_shouldRejectInvalidQuantity()
    {
        // arrange
        ShoppingCartRepository repository =
                mock(ShoppingCartRepository.class);

        ProductService productService =
                mock(ProductService.class);

        ShoppingCartService service =
                new ShoppingCartService(repository, productService);

        // act and assert

        assertThrows(IllegalArgumentException.class,
                () -> service.updateQuantity(4, 1, -5));

        verify(repository, never()).save(any(CartItem.class));
    }

    // test 4 - clear the cart
    @Test
    void clearCart_shouldDeleteUsersCartItems()
    {

        // arrange
        ShoppingCartRepository repository =
                mock(ShoppingCartRepository.class);

        ProductService productService =
                mock(ProductService.class);

        ShoppingCartService service =
                new ShoppingCartService(repository, productService);

        // act
        service.clearCart(4);

        // assert
        verify(repository).deleteByUserId(4);

    }
}
