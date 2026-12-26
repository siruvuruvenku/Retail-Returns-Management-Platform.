package com.enterprise.retail.dto.response;
import java.math.BigDecimal;
import java.util.UUID;
public record ProductResponse(UUID id,String sku,String name,String barcode,String rfid,String category,String supplier,BigDecimal price){}
