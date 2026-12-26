package com.enterprise.retail.dto.response;
import java.util.UUID;
public record InventoryResponse(UUID id,UUID warehouseId,UUID productId,int available,int reserved,int damaged,int unsellable){}
