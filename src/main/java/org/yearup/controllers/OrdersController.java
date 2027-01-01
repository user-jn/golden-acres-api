package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Order;
import org.yearup.models.User;
import org.yearup.service.OrderService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/orders")
@CrossOrigin
@PreAuthorize("isAuthenticated()")

public class OrdersController {
    private final OrderService orderService;
    private final UserService userService;

    // constructor
    public OrdersController(OrderService orderService,
                            UserService userService)
    {
        this.orderService = orderService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Order> checkout(Principal principal)
    {
        // get the currently logged in username
        String userName = principal.getName();

        // retrieve the corresponding customer
        User user = userService.getByUserName(userName);

        if (user == null)
        {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED);
        }

        // retrieve the customer's ID
        int userId = user.getId();

        // create the order from customer's shopping cart
        Order order = orderService.checkout(userId);


        // return the completed order with status 201
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(order);
    }
}
