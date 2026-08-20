package com.istad.pisey.e_commerce.feature.order;

import com.istad.pisey.e_commerce.feature.order.dto.OrderLineRequest;
import com.istad.pisey.e_commerce.feature.order.dto.OrderRequest;
import com.istad.pisey.e_commerce.feature.order.dto.OrderResponse;
import com.istad.pisey.e_commerce.feature.product.Product;
import com.istad.pisey.e_commerce.feature.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderLineRepository orderLineRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest orderRequest) {
        Order order = orderMapper.toEntity(orderRequest);
        order.setOrderedAt(Instant.now());
        order.setStatus(true);
        order.setDelete(false);

        List<OrderLine> orderLines = new ArrayList<>();
        for (OrderLineRequest lineRequest : orderRequest.orderLines()) {
            Product product = productRepository.findByCode(lineRequest.productCode())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
                            "Product not found with code: " + lineRequest.productCode()));
            
            OrderLine orderLine = new OrderLine();
            orderLine.setProduct(product);
            orderLine.setQty(lineRequest.qty());
            orderLine.setOrder(order);
            orderLines.add(orderLine);
        }

        order = orderRepository.save(order);
        orderLineRepository.saveAll(orderLines);
        order.setOrderLines(orderLines);

        return orderMapper.toOrderResponse(order);
    }

    @Override
    @Transactional
    public OrderResponse updateOrder(UUID id, OrderRequest orderRequest) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));

        order.setCustomerId(orderRequest.customerId());
        order.setDiscount(orderRequest.discount());
        order.setAddress(orderRequest.address());
        order.setRemark(orderRequest.remark());

        // Update order lines: for simplicity, clear and re-add (can be optimized)
        orderLineRepository.deleteAll(order.getOrderLines());
        
        List<OrderLine> orderLines = new ArrayList<>();
        for (OrderLineRequest lineRequest : orderRequest.orderLines()) {
            Product product = productRepository.findByCode(lineRequest.productCode())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
                            "Product not found with code: " + lineRequest.productCode()));

            OrderLine orderLine = new OrderLine();
            orderLine.setProduct(product);
            orderLine.setQty(lineRequest.qty());
            orderLine.setOrder(order);
            orderLines.add(orderLine);
        }
        
        orderLineRepository.saveAll(orderLines);
        order.setOrderLines(orderLines);
        
        return orderMapper.toOrderResponse(orderRepository.save(order));
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        return orderMapper.toOrderResponseList(orderRepository.findAll());
    }

    @Override
    public List<OrderResponse> getMyOrders(Jwt jwt) {
        String customerId = jwt.getSubject();
        return orderMapper.toOrderResponseList(orderRepository.findByCustomerId(customerId));
    }

    @Override
    public OrderResponse getOrderById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
        return orderMapper.toOrderResponse(order);
    }

    @Override
    @Transactional
    public void deleteOrder(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
        order.setDelete(true);
        orderRepository.save(order);
    }
}
