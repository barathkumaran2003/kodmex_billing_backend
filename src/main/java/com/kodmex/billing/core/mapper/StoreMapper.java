// StoreMapper.java
package com.kodmex.billing.core.mapper;

import com.kodmex.billing.core.dto.*;
import com.kodmex.billing.core.entity.Store;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface StoreMapper {
    StoreResponseDTO toResponse(Store entity);

    @Mapping(target = "id", ignore = true)
    Store toEntity(StoreRequestDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(StoreRequestDTO dto, @MappingTarget Store entity);
}
