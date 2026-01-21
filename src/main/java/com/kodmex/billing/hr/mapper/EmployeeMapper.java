// EmployeeMapper.java
package com.kodmex.billing.hr.mapper;

import com.kodmex.billing.hr.dto.*;
import com.kodmex.billing.hr.entity.Employee;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    EmployeeResponseDTO toResponse(Employee entity);

    @Mapping(target = "id", ignore = true)
    Employee toEntity(EmployeeRequestDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(EmployeeRequestDTO dto, @MappingTarget Employee entity);
}
