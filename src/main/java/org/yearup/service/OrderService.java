package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Order;
import org.yearup.repository.OrderRepository;
import org.yearup.repository.OrderLineItemRepository;

import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.models.OrderLineItem;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderLineItemRepository orderLineItemRepository;
    private final ShoppingCartService shoppingCartService;
    private final ProfileService profileService;

    // constructor dependency injection
    public OrderService(
            OrderRepository orderRepository,
            OrderLineItemRepository orderLineItemRepository,
            ShoppingCartService shoppingCartService,
            ProfileService profileService) {
        this.orderRepository = orderRepository;
        this.orderLineItemRepository = orderLineItemRepository;
        this.shoppingCartService = shoppingCartService;
        this.profileService = profileService;
    }

    @Transactional
    public Order checkout(int userId) {
        // get the customer's shopping cart
        ShoppingCart cart =
                shoppingCartService.getByUserId(userId);

        // prevent checkout with an empty cart
        if (cart.getItems().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Shopping cart is empty");
        }

        // retrieve the customer's shipping information
        Profile profile = profileService.getByUserId(userId);
        if (profile == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Customer profile not found");
        }

        // create and save the order
        Order order = new Order(userId, profile);
        order = orderRepository.save(order);

        // convert each cart item into an order line item
        for (ShoppingCartItem item : cart.getItems().values()) {
            OrderLineItem lineItem =
                    new OrderLineItem(order.getOrderId(), item);

            // save the order line item
            OrderLineItem saved =
                    orderLineItemRepository.save(lineItem);

            // include the saved item in the API response
            order.addLineItem(saved);
        }

        // clear the customer's shopping cart
        shoppingCartService.clearCart(userId);


        // now return the completed order
        return order;
    }

}
