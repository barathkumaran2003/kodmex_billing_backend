// AuditTrailMapper.java
package com.kodmex.billing.audit.mapper;

import com.kodmex.billing.audit.dto.*;
import com.kodmex.billing.audit.entity.AuditTrail;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AuditTrailMapper {
    AuditTrailResponseDTO toResponse(AuditTrail entity);
}
