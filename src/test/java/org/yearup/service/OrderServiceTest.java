package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.*;
import org.yearup.repository.OrderRepository;
import org.yearup.repository.OrderLineItemRepository;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OrderServiceTest {

    // test - successful checkout
    @Test
    void checkout_shouldCreateOrderAndClearCart()
    {
        // arrange
        OrderRepository orderRepository =
                mock(OrderRepository.class);

        OrderLineItemRepository lineRepository =
                mock(OrderLineItemRepository.class);

        ShoppingCartService cartService =
                mock(ShoppingCartService.class);

        ProfileService profileService =
                mock(ProfileService.class);

        OrderService service = new OrderService(
                orderRepository,
                lineRepository,
                cartService,
                profileService);

        // sample product
        Product bananas = new Product();
        bananas.setProductId(1);
        bananas.setName("Organic Bananas");
        bananas.setPrice(new BigDecimal("3.99"));

        // created a shopping cart item
        ShoppingCartItem item = new ShoppingCartItem();
        item.setProduct(bananas);
        item.setQuantity(2);

        // now create the customer's shopping cart
        ShoppingCart cart = new ShoppingCart();
        cart.add(item);

        // create the customer's profile
        Profile profile = new Profile();
        profile.setUserId(4);
        profile.setAddress("123 Test Street");
        profile.setCity("Test City");
        profile.setState("TX");
        profile.setZip("12345");

        when(cartService.getByUserId(4))
                .thenReturn(cart);

        when(profileService.getByUserId(4))
                .thenReturn(profile);

        // simulate the database assigning an order ID
        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation ->
                {
                    Order order = invocation.getArgument(0);
                    order.setOrderId(1);
                    return order;
                });

        // now simulate saving an order line item
        when(lineRepository.save(any(OrderLineItem.class)))
                .thenAnswer(invocation ->
                        invocation.getArgument(0));

        // act
        Order actual = service.checkout(4);

        // assert
        assertNotNull(actual);
        assertEquals(1, actual.getOrderId());
        assertEquals(4, actual.getUserId());
        assertEquals("123 Test Street", actual.getAddress());

        assertEquals(1, actual.getLineItems().size());

        OrderLineItem savedItem = actual.getLineItems().get(0);

        assertEquals(1, savedItem.getProductId());
        assertEquals(2, savedItem.getQuantity());
        assertEquals(new BigDecimal("3.99"),
                savedItem.getSalesPrice());

        // verify the correct database operations
        verify(orderRepository).save(any(Order.class));
        verify(lineRepository).save(any(OrderLineItem.class));
        verify(cartService).clearCart(4);

    }
    // test - checkout with an empty cart
    @Test
    void checkout_shouldRejectEmptyCart()
    {

        // arrange
        OrderRepository orderRepository =
                mock(OrderRepository.class);

        OrderLineItemRepository lineRepository =
                mock(OrderLineItemRepository.class);

        ShoppingCartService cartService =
                mock(ShoppingCartService.class);

        ProfileService profileService =
                mock(ProfileService.class);

        OrderService service = new OrderService(
                orderRepository,
                lineRepository,
                cartService,
                profileService);

        when(cartService.getByUserId(4))
                .thenReturn(new ShoppingCart());

        // act
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.checkout(4));

        // assert

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verify(orderRepository, never()).save(any(Order.class));
        verify(cartService, never()).clearCart(4);

    }

    // test - checkout without a profile
    @Test
    void checkout_shouldRejectMissingProfile()
    {
        // arrange
        OrderRepository orderRepository =
                mock(OrderRepository.class);

        OrderLineItemRepository lineRepository =
                mock(OrderLineItemRepository.class);

        ShoppingCartService cartService =
                mock(ShoppingCartService.class);

        ProfileService profileService =
                mock(ProfileService.class);


        OrderService service = new OrderService(
                orderRepository,
                lineRepository,
                cartService,
                profileService);

        Product product = new Product();
        product.setProductId(1);

        ShoppingCartItem item = new ShoppingCartItem();
        item.setProduct(product);

        ShoppingCart cart = new ShoppingCart();
        cart.add(item);

        when(cartService.getByUserId(4))
                .thenReturn(cart);

        when(profileService.getByUserId(4))
                .thenReturn(null);

        // act

        assertThrows(ResponseStatusException.class,
                () -> service.checkout(4));

        // assert
        verify(orderRepository, never()).save(any(Order.class));
        verify(cartService, never()).clearCart(4);
    }

    // test - a failed checkout does not clear the cart
    @Test
    void checkout_shouldNotClearCartWhenSavingFails(){

        // arrange
        OrderRepository orderRepository =
                mock(OrderRepository.class);

        OrderLineItemRepository lineRepository =
                mock(OrderLineItemRepository.class);

        ShoppingCartService cartService =
                mock(ShoppingCartService.class);

        ProfileService profileService =
                mock(ProfileService.class);

        OrderService service = new OrderService(
                orderRepository,
                lineRepository,
                cartService,
                profileService);

        Product product = new Product();
        product.setProductId(1);
        product.setPrice(new BigDecimal("3.99"));

        ShoppingCartItem item = new ShoppingCartItem();
        item.setProduct(product);

        ShoppingCart cart = new ShoppingCart();
        cart.add(item);


        when(cartService.getByUserId(4))
                .thenReturn(cart);


        when(profileService.getByUserId(4))
                .thenReturn(new Profile());

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation ->
                {
                    Order order = invocation.getArgument(0);
                    order.setOrderId(1);
                    return order;
                });

        // simulate a failure while saving the order line
        when(lineRepository.save(any(OrderLineItem.class)))
                .thenThrow(new IllegalStateException(
                        "Database save failed"));

        // act

        assertThrows(IllegalStateException.class,
                () -> service.checkout(4));

        // assert
        verify(cartService, never()).clearCart(4);

    }
}
