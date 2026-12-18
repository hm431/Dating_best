package com.coolguys.order_manager.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import com.coolguys.order_manager.model.dto.OrderCreation;
import com.coolguys.order_manager.model.dto.OrderModification;
import com.coolguys.order_manager.model.entity.OrderEntity;

@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface OrderMapper {

    OrderEntity toEntity(OrderCreation orderCreation);

    OrderCreation toCreation(OrderEntity orderEntity);

    OrderEntity toEntity(OrderModification orderModification);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void applyModification(OrderModification orderModification, @MappingTarget OrderEntity orderEntity);
}
