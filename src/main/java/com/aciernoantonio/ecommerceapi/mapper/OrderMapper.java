package com.aciernoantonio.ecommerceapi.mapper;

import com.aciernoantonio.ecommerceapi.dto.response.OrderItemResponse;
import com.aciernoantonio.ecommerceapi.dto.response.OrderResponse;
import com.aciernoantonio.ecommerceapi.entity.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class OrderMapper {

    private final OrderItemMapper orderItemMapper;

    public OrderMapper(OrderItemMapper orderItemMapper) {
        this.orderItemMapper = orderItemMapper;
    }

    public static OrderResponse toDTO (Order order) {
        if(order == null) return null;
        OrderResponse orderResponse = new OrderResponse();
        orderResponse.setId(order.getId());
        orderResponse.setOrderDate(order.getOrderDate());
        orderResponse.setOrderStatus(order.getOrderStatus());
        orderResponse.setItems(order.getOrderItems()
                .stream()
                .map(OrderItemMapper::toDTO)
                .toList());
        BigDecimal total = orderResponse.getItems()
                .stream()
                .map(OrderItemResponse::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        orderResponse.setTotal(total);
        return orderResponse;
    }
}
