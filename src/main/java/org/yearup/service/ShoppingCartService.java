package org.yearup.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.ShoppingCartRepository;

import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCartItem;

import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ShoppingCartService
{
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        // create an empty shopping cart
        ShoppingCart cart = new ShoppingCart();

        // retrieve the current user's cart rows
        List<CartItem> cartItems =
                shoppingCartRepository.findByUserId(userId);

        // for loop - to loop through each cart item
        for (CartItem cartItem : cartItems)
        {
            // retrieve the full product information
            Product product =
                    productService.getById(cartItem.getProductId());

            if (product != null) {
                // create a detailed shopping cart item
                ShoppingCartItem item = new ShoppingCartItem();

                item.setProduct(product);
                item.setQuantity(cartItem.getQuantity());

                // add the item to the shopping cart
                cart.add(item);
            }

        }
        return cart;
    }

        @Transactional
        public boolean addProduct(int userId, int productId) {
            // make sure the product exists
            if (productService.getById(productId) == null)
            {
                return false;
            }
            // check if the product is already in the user's cart
            CartItem cartItem = shoppingCartRepository
                    .findByUserIdAndProductId(userId, productId);
            if (cartItem == null)
            {
                // create a new cart item
                cartItem = new CartItem();

                cartItem.setUserId(userId);
                cartItem.setProductId(productId);
                cartItem.setQuantity(1);
            }
            else
            {
                // increase the existing quantity by one
                cartItem.setQuantity(cartItem.getQuantity() + 1);
            }

            // then save the new or updated cart items
            shoppingCartRepository.save(cartItem);

            return true;
        }
            // update quantity method
            @Transactional
            public boolean updateQuantity(int userId, int productId, int quantity) {
                // reject invalid quantities
                if (quantity < 1) {
                    throw new IllegalArgumentException(
                            "Quantity must be at least 1");
                }

                // find the existing cart item
                CartItem cartItem = shoppingCartRepository
                        .findByUserIdAndProductId(userId, productId);

                // the item must already exist in the cart
                if (cartItem == null) {
                    return false;
                }

                // replace the quantity
                cartItem.setQuantity(quantity);

                // save the updated cart item
                shoppingCartRepository.save(cartItem);

                return true;
            }



            @Transactional
            public void clearCart(int userId)
            {
                // delete all cart items belonging to the current user
                shoppingCartRepository.deleteByUserId(userId);
            }


}