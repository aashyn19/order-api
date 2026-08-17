package com.example.order.service;

import org.springframework.stereotype.Service;

import com.example.order.dto.OrderRequest;
import com.example.order.dto.OrderResponse;

@Service
public class OrderService {

    public OrderResponse calculateOrder(OrderRequest request) {

        Double total = request.getTotal();

        Double discount = 0.0;

        if (total > 100) {
            discount = total * 0.10;
        }

        Double finalTotal = total - discount;

        OrderResponse response = new OrderResponse(
                request.getCustomerName(),
                request.getProductName(),
                total,
                discount,
                finalTotal
        );

        return response;
    }
}