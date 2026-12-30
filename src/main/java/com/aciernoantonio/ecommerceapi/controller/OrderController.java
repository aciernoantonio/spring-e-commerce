package com.aciernoantonio.ecommerceapi.controller;

import com.aciernoantonio.ecommerceapi.dto.request.OrderRequest;
import com.aciernoantonio.ecommerceapi.dto.response.OrderResponse;
import com.aciernoantonio.ecommerceapi.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        return new ResponseEntity<>(orderService.getAllOrders(), HttpStatus.OK);
    }

    @GetMapping("/getAllOrdersByUser")
    public ResponseEntity<List<OrderResponse>> getAllOrdersByUser(@AuthenticationPrincipal UserDetails userDetails) {
        List<OrderResponse> orders = orderService.getAllOrdersByUser(userDetails.getUsername());
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable Long id,  @AuthenticationPrincipal UserDetails userDetails) {
        return new ResponseEntity<>(orderService.getOrderById(id, userDetails.getUsername()), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody OrderRequest orderRequest, @AuthenticationPrincipal UserDetails userDetails) {
        OrderResponse orderResponse = orderService.createOrder(orderRequest, userDetails.getUsername());
        return new ResponseEntity<>(orderResponse, HttpStatus.CREATED);
    }

}
