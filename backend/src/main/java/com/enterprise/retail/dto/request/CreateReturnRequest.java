package com.enterprise.retail.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public record CreateReturnRequest(@NotBlank @Size(max=100) String reason,@Size(max=100) String customerId,@Size(max=100) String warehouseId){}
