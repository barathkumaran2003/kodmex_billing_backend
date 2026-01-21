// ProductMapper.java
package com.kodmex.billing.inventory.mapper;

import com.kodmex.billing.inventory.dto.*;
import com.kodmex.billing.inventory.entity.Product;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponseDTO toResponse(Product entity);

    @Mapping(target = "id", ignore = true)
    Product toEntity(ProductRequestDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(ProductRequestDTO dto, @MappingTarget Product entity);
}
