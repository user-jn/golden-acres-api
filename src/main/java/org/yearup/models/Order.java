package org.yearup.models;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")

public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private int orderID;

    @Column(name = "user_id")
    private int userId;

    private LocalDateTime date;     // Records the date and time of checkout

    private String address;
    private String city;
    private String state;
    private String zip;

    @Column(name = "shipping_amount")
    private BigDecimal shippingAmount = BigDecimal.ZERO; // Sets shipping cost to $0 by default


    /* return order items in the API response.
       prevents JPA from treating the Java list as a database column
     */
    @Transient
    private List<OrderLineItem> lineItems = new ArrayList<>();

    // required by JPA
    public Order()
    {
    }


    // create the order using the customer's profile
    public Order(int userId, Profile profile) // Provides the customer's shipping information
    {
        this.userId = userId;
        this.date = LocalDateTime.now();
        this.address = profile.getAddress();
        this.city = profile.getCity();
        this.state = profile.getState();
        this.zip = profile.getZip();
    }

        public int getOrderID()
        {
            return orderID;
        }

        public void setOrderId(int orderId)
        {
            this.orderID = orderId;
        }

        public int getUserId()
        {
            return userId;
        }

        public LocalDateTime getDate()
        {
            return date;
        }

        public String getAddress()
        {
            return address;
        }

        public String getCity()
        {
            return city;
        }
        public String getState()
        {
            return state;
        }

        public String getZip()
        {
            return zip;
        }

    public BigDecimal getShippingAmount()
    {
        return shippingAmount;
    }

        public List<OrderLineItem> getLineItems()
        {
            return lineItems;
        }

        public void addLineItem(OrderLineItem item)
        {
            lineItems.add(item);
    }

}

