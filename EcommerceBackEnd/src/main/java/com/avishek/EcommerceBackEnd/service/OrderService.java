package com.avishek.EcommerceBackEnd.service;

import com.avishek.EcommerceBackEnd.model.Order;
import com.avishek.EcommerceBackEnd.model.OrderItem;
import com.avishek.EcommerceBackEnd.model.Product;
import com.avishek.EcommerceBackEnd.model.dto.OrderItemRequest;
import com.avishek.EcommerceBackEnd.model.dto.OrderItemResponse;
import com.avishek.EcommerceBackEnd.model.dto.OrderRequest;
import com.avishek.EcommerceBackEnd.model.dto.OrderResponse;
import com.avishek.EcommerceBackEnd.repo.OrderRepo;
import com.avishek.EcommerceBackEnd.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private OrderRepo orderRepo;

    public OrderResponse placeOrder(OrderRequest orderRequest) {
                Order order =  new Order();

                String orderId = "ORD"+UUID.randomUUID().toString().substring(0,8).toUpperCase();
                order.setOrderId(orderId);

                order.setCustomerName(orderRequest.customerName());

                order.setEmail(orderRequest.email());

                order.setStatus("PLACED");

                order.setOrderDate(LocalDate.now());

                List<OrderItem> orderItems = new ArrayList<>();

                for(OrderItemRequest itemRequest : orderRequest.items()){
                    Product product = productRepo.findById(itemRequest.productId()).orElseThrow(() -> new RuntimeException("Product Not Found"));

                    product.setStockQuantity(product.getStockQuantity()- itemRequest.quantity());
                    productRepo.save(product);

                    OrderItem orderItem = OrderItem.builder()
                                    .product(product)
                                            .quantity(itemRequest.quantity())
                                                    .totalPrice(product.getPrice().multiply(BigDecimal.valueOf(itemRequest.quantity())))
                                                            .order(order)
                                                                    .build();


                    orderItems.add(orderItem);


                }
                order.setOrderItems(orderItems);
                Order savedOrder = orderRepo.save(order);

        List<OrderItemResponse> itemResponses  = new ArrayList<>();

        for(OrderItem item : order.getOrderItems()){
            OrderItemResponse orderItemResponse = new OrderItemResponse(
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getTotalPrice()


            );
            itemResponses.add(orderItemResponse);
        }

        OrderResponse orderResponse = new OrderResponse(savedOrder.getOrderId(),
                savedOrder.getCustomerName(),
                savedOrder.getEmail(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
                itemResponses);

        return orderResponse;

    }

    public List<OrderResponse> getAllOrderResponses() {
        List<Order> orders = orderRepo.findAll();

        List<OrderResponse> responses = new ArrayList<>();

        for(Order order : orders){
            List<OrderItemResponse> itemResponses = new ArrayList<>();

            for(OrderItem item : order.getOrderItems()){

                OrderItemResponse orderItemResponse = new OrderItemResponse(
                        item.getProduct().getName().toUpperCase(),
                        item.getQuantity(),
                        item.getTotalPrice()
                );

                itemResponses.add(orderItemResponse);

            }

            OrderResponse response = new OrderResponse(order.getOrderId(), order.getCustomerName(), order.getEmail(), "PLACED",order.getOrderDate(),itemResponses);

            responses.add(response);

        }



        return responses;
    }
}
