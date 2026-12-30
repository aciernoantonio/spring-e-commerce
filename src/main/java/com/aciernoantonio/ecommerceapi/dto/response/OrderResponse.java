package com.aciernoantonio.ecommerceapi.dto.response;

import com.aciernoantonio.ecommerceapi.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {

    private Long id;
    private LocalDate orderDate;
    private OrderStatus orderStatus;
    private List<OrderItemResponse> items;
    private BigDecimal total;
}
