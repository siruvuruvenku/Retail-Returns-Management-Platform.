package com.enterprise.retail.dto.response;
import com.enterprise.retail.domain.ReturnStatus;
import java.time.Instant;
import java.util.UUID;
public record ReturnResponse(UUID id,String reference,String reason,ReturnStatus status,String customerId,String warehouseId,Instant createdAt,Instant updatedAt){}
