package com.enterprise.retail.dto.request;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record ProductRequest(@NotBlank @Size(max=100) String sku,@NotBlank @Size(max=255) String name,@Size(max=100) String barcode,@Size(max=100) String rfid,@Size(max=100) String category,@Size(max=255) String supplier,@NotNull @Positive BigDecimal price){}
