package com.aciernoantonio.ecommerceapi.mapper;

import com.aciernoantonio.ecommerceapi.dto.response.OrderItemResponse;
import com.aciernoantonio.ecommerceapi.entity.Order;
import com.aciernoantonio.ecommerceapi.entity.OrderItem;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class OrderItemMapper {
    public static OrderItemResponse toDTO(OrderItem orderItem) {
        if(orderItem == null) return null;
        OrderItemResponse orderItemResponse = new OrderItemResponse();
        orderItemResponse.setProductId(orderItem.getProduct().getId());
        orderItemResponse.setProductName(orderItem.getProduct().getName());
        orderItemResponse.setQuantity(orderItem.getQuantity());
        orderItemResponse.setUnitPrice(orderItem.getUnitPrice());

        orderItemResponse.setSubtotal(
                orderItem.getUnitPrice().multiply(
                        BigDecimal.valueOf(orderItem.getQuantity())
                )
        );

        return orderItemResponse;
    }
}
