// InvoiceMapper.java
package com.kodmex.billing.billing.mapper;

import com.kodmex.billing.billing.dto.*;
import com.kodmex.billing.billing.entity.Invoice;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface InvoiceMapper {
    InvoiceResponseDTO toResponse(Invoice entity);

    @Mapping(target = "id", ignore = true)
    Invoice toEntity(InvoiceRequestDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(InvoiceRequestDTO dto, @MappingTarget Invoice entity);
}
