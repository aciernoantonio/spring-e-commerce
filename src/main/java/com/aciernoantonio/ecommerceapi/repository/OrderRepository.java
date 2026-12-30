package com.aciernoantonio.ecommerceapi.repository;

import com.aciernoantonio.ecommerceapi.dto.response.OrderResponse;
import com.aciernoantonio.ecommerceapi.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    public List<Order> findAllByUserId(Long id);
}
