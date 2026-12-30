package com.aciernoantonio.ecommerceapi.controller;

import com.aciernoantonio.ecommerceapi.dto.request.OrderRequest;
import com.aciernoantonio.ecommerceapi.dto.response.OrderResponse;
import com.aciernoantonio.ecommerceapi.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody OrderRequest orderRequest, @AuthenticationPrincipal UserDetails userDetails) {
        OrderResponse orderResponse = orderService.createOrder(orderRequest, userDetails.getUsername());
        return new ResponseEntity<>(orderResponse, HttpStatus.CREATED);
    }

}
