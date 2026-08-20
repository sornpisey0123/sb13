package com.istad.pisey.e_commerce.feature.order;

import com.istad.pisey.e_commerce.feature.order.dto.OrderLineResponse;
import com.istad.pisey.e_commerce.feature.order.dto.OrderRequest;
import com.istad.pisey.e_commerce.feature.order.dto.OrderResponse;
import com.istad.pisey.e_commerce.feature.product.ProductMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ProductMapper.class})
public interface OrderMapper {

    OrderResponse toOrderResponse(Order order);

    List<OrderResponse> toOrderResponseList(List<Order> orders);

    @Mapping(target = "orderLines", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "delete", ignore = true)
    @Mapping(target = "orderedAt", ignore = true)
    @Mapping(target = "status", ignore = true)
    Order toEntity(OrderRequest orderRequest);

    OrderLineResponse toOrderLineResponse(OrderLine orderLine);
}
