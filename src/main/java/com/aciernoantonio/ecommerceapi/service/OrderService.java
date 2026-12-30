package com.aciernoantonio.ecommerceapi.service;

import com.aciernoantonio.ecommerceapi.dto.request.OrderItemRequest;
import com.aciernoantonio.ecommerceapi.dto.request.OrderRequest;
import com.aciernoantonio.ecommerceapi.dto.response.OrderResponse;
import com.aciernoantonio.ecommerceapi.entity.Order;
import com.aciernoantonio.ecommerceapi.entity.OrderItem;
import com.aciernoantonio.ecommerceapi.entity.Product;
import com.aciernoantonio.ecommerceapi.entity.User;
import com.aciernoantonio.ecommerceapi.enums.OrderStatus;
import com.aciernoantonio.ecommerceapi.exception.InsufficientStockException;
import com.aciernoantonio.ecommerceapi.exception.OrderNotFoundException;
import com.aciernoantonio.ecommerceapi.exception.ProductNotFoundException;
import com.aciernoantonio.ecommerceapi.mapper.OrderMapper;
import com.aciernoantonio.ecommerceapi.repository.OrderRepository;
import com.aciernoantonio.ecommerceapi.repository.ProductRepository;
import com.aciernoantonio.ecommerceapi.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,  UserRepository userRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public OrderResponse createOrder(OrderRequest orderRequest, String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDate.now());
        order.setOrderStatus(OrderStatus.IN_PROGRESS);

        Set<Long> productIds = new HashSet<>();

        for (OrderItemRequest item : orderRequest.getItems()) {
            if (!productIds.add(item.getProductId())) {
                throw new IllegalArgumentException(
                        "Non puoi inserire lo stesso prodotto più volte nell'ordine"
                );
            }
        }

        for(OrderItemRequest itemRequest : orderRequest.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new ProductNotFoundException("Product not found"));
            if (product.getStock() < itemRequest.getQuantity()) throw new InsufficientStockException("Stock insufficiente per il prodotto: " + product.getName());
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setUnitPrice(product.getPrice());
            order.getOrderItems().add(orderItem);
            product.setStock(product.getStock() - orderItem.getQuantity());
        }

        Order savedOrder = orderRepository.save(order);

        return OrderMapper.toDTO(savedOrder);
    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(OrderMapper::toDTO)
                .toList();
    }

    public List<OrderResponse> getAllOrdersByUser(String username) {
        User user = userRepository.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException(username));
        return orderRepository.findAllByUserId(user.getId())
                .stream()
                .map(OrderMapper::toDTO)
                .toList();
    }

    public OrderResponse getOrderById(Long id, String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));
        Order order = orderRepository.findByIdAndUserId(id, user.getId()).orElseThrow(() -> new OrderNotFoundException("Order not found"));
        return OrderMapper.toDTO(order);
    }
}
