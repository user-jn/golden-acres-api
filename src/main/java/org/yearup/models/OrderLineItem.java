package org.yearup.models;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "order_line_items")

public class OrderLineItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_line_item_id")
    private int orderLineItemId;

    @Column(name = "order_id")
    private int orderId;

    @Column(name = "product_id")
    private int productId;

    @Column(name = "sales_price")
    private BigDecimal salesPrice;

    private int quantity;

    private BigDecimal discount;

    // include the product details in the API response
    @Transient
    private Product product;

    // JPA required
    public OrderLineItem()
    {
    }

    // convert a shopping cart item into an order line item
    public OrderLineItem(int orderId, ShoppingCartItem item)
    {
        this.orderId = orderId;
        this.productId = item.getProductId();
        this.product = item.getProduct();
        this.salesPrice = item.getProduct().getPrice();
        this.quantity = item.getQuantity();
        this.discount = item.getDiscountPercent();
    }

    public int getOrderLineItemId()
    {
        return orderLineItemId;
    }

    public int getOrderId()
    {
        return orderId;
    }

    public int getProductId()
    {
        return productId;
    }

    public BigDecimal getSalesPrice()
    {
        return salesPrice;
    }

    public int getQuantity()
    {
        return quantity;
    }

    public BigDecimal getDiscount()
    {
        return discount;
    }

    public Product getProduct()
    {
        return product;
    }

}
