package com.istad.pisey.e_commerce.feature.order;

import com.istad.pisey.e_commerce.feature.order.dto.OrderRequest;
import com.istad.pisey.e_commerce.feature.order.dto.OrderResponse;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;
import java.util.UUID;

public interface OrderService {
    OrderResponse createOrder(OrderRequest orderRequest);
    OrderResponse updateOrder(UUID id, OrderRequest orderRequest);
    List<OrderResponse> getAllOrders();
    List<OrderResponse> getMyOrders(Jwt jwt);
    OrderResponse getOrderById(UUID id);
    void deleteOrder(UUID id);
}
