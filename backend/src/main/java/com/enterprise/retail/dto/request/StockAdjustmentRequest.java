package com.enterprise.retail.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
public record StockAdjustmentRequest(@NotNull UUID warehouseId,@NotNull UUID productId,@NotNull Integer quantity,@NotBlank String reason){}
