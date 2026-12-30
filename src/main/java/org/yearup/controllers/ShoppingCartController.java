package org.yearup.controllers;

import org.yearup.models.ShoppingCart;
import org.yearup.models.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;
import java.security.Principal;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.yearup.models.ShoppingCartItem;

// convert this class to a REST controller
@RestController
@RequestMapping("/cart")
@CrossOrigin

// only logged in user's should have access to these actions
@PreAuthorize("isAuthenticated()")

public class ShoppingCartController
{
    // a shopping cart controller depends on the service layer
    private ShoppingCartService shoppingCartService;
    private UserService userService;

    // add constructor
    public ShoppingCartController(ShoppingCartService shoppingCartService,
                                  UserService userService)
    {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }


    // each method in this controller requires a Principal object as a parameter
    //This prevents us from relying on a user ID supplied by the customer, which could otherwise allow someone to request another person's cart.
    @GetMapping
    public ShoppingCart getCart(Principal principal)
    {
        // get the currently logged in username
        String userName = principal.getName();

        // find database user by username
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // use the shoppingCartService to get all items in the cart and return the cart
      return shoppingCartService.getByUserId(userId);
    }
    // add a POST method to add a product to the cart - the url should be
    // https://localhost:8080/cart/products/15  (15 is the productId to be added)
    // return the updated cart with status 201 Created
    @PostMapping("/products/{productId}")
    public ResponseEntity<ShoppingCart> addProduct(
            @PathVariable int productId,
            Principal principal)
    {
        // get the currently logged in user
        String userName = principal.getName();

        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // add the selected product to the user's cart
        boolean added =
                shoppingCartService.addProduct(userId, productId);


        if (!added)
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        // retrieve the updated shopping cart
        ShoppingCart cart =
                shoppingCartService.getByUserId(userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }




    // add a PUT method to update an existing product in the cart - the url should be
    // https://localhost:8080/cart/products/15  (15 is the productId to be updated)
    // the BODY should be a ShoppingCartItem - quantity is the only value that will be updated; return the cart (200 OK)
    @PutMapping("/products/{productId}")
    public ShoppingCart updateProduct(
            @PathVariable int productId,
            @RequestBody ShoppingCartItem item,
            Principal principal)
    {
        // get the currently logged in user
        String userName = principal.getName();

        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // validate the requested quantity
        if (item.getQuantity() < 1)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }

        // update the product quantity
        boolean updated = shoppingCartService.updateQuantity(
                userId,
                productId,
                item.getQuantity());

        // check if the product exist in the cart
        if (!updated)
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        //return the updated shopping cart
        return shoppingCartService.getByUserId(userId);
    }

    // add a DELETE method to clear all products from the current users cart
    // https://localhost:8080/cart  - return the (now empty) cart so the front end can refresh it (200 OK)
    @DeleteMapping
    public ShoppingCart clearCart(Principal principal)
    {
        // get the currently logged in user
        String userName = principal.getName();

        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // clear the user's shopping cart
        shoppingCartService.clearCart(userId);

        // return the empty shopping cart
        return shoppingCartService.getByUserId(userId);
    }

}
