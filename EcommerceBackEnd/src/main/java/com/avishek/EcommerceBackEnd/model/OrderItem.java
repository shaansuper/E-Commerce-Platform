package com.avishek.EcommerceBackEnd.model;

import com.avishek.EcommerceBackEnd.repo.OrderRepo;
import com.avishek.EcommerceBackEnd.repo.ProductRepo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;

@Data
@Entity(name = "orderitems")
@NoArgsConstructor
@AllArgsConstructor
@Builder /** Helps in setting or initialising objects without constructor. We can simply write
        OrderItem item = OrderItem.builder()
        .product(product)
        .quantity(3)
        .totalPrice(new BigDecimal("1500"))
        .build();
 **/
public class OrderItem {




    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /** Many Order items can share the same product, so many to one**/
    @ManyToOne
    private Product product;

    private int quantity;

    private BigDecimal totalPrice;

    /** Many Order items can share the same order (Order Item1 , Order Item2 ... All may belong to the same order), so many to one
     * @Fetchtype:- FetchType is Lazy because the Order class loads only when there is need ffor an order item to go and look something inside order, otherwise order class doesnt loads**/
    @ManyToOne(fetch = FetchType.LAZY)
    private Order order;
}
