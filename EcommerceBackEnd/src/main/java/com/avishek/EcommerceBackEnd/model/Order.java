package com.avishek.EcommerceBackEnd.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

/**
 * 📎 Reference Diagram
 *
 * <img src="../../../resources/docs/OrderAndOrderItemModels.png" width="500"/>
 */


@Entity(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true)
    private String orderId;

    private String customerName;

    private String email;

    private String status;

    private LocalDate orderDate;

    /** Cascade Type:- WHen a operation is performed on the parent (Order) , same operation should be applied to the child (OrderItem)
     *  When you save Order → OrderItems will be automatically saved
     *  When you update Order → OrderItems will be updated
     *  When you delete Order → OrderItems will be deleted
     * Without Cascade:-
     * * orderRepo.save(order);
     * * orderItemRepo.save(item1);
     * * orderItemRepo.save(item2);
     * * orderItemRepo.save(item3);
     *
     * With Cascade :-
     * * orderRepo.save(order);
     * **/

    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;

}
