package com.enterprise.retail.service.impl;
import com.enterprise.retail.common.ApiExceptionHandler.*;
import com.enterprise.retail.domain.Inventory;
import com.enterprise.retail.dto.request.StockAdjustmentRequest;
import com.enterprise.retail.dto.response.InventoryResponse;
import com.enterprise.retail.repository.InventoryRepository;
import com.enterprise.retail.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
@Service @RequiredArgsConstructor @Slf4j
public class InventoryServiceImpl implements InventoryService {
  private final InventoryRepository inventoryRepository;
  @Override public List<InventoryResponse> getAllInventory(){return inventoryRepository.findByTenantId(ServiceSupport.tenant()).stream().map(this::toResponse).toList();}
  @Override @Transactional public InventoryResponse addStock(StockAdjustmentRequest r){if(r.quantity()<0)throw new BadRequestException("Add stock quantity must be positive");return apply(r,r.quantity());}
  @Override @Transactional public InventoryResponse removeStock(StockAdjustmentRequest r){if(r.quantity()<0)throw new BadRequestException("Remove stock quantity must be positive");return apply(r,-r.quantity());}
  @Override @Transactional public InventoryResponse adjustStock(StockAdjustmentRequest r){return apply(r,r.quantity());}
  private InventoryResponse apply(StockAdjustmentRequest r,int delta){
    String tenant=ServiceSupport.tenant();
    Inventory inv=inventoryRepository.findByTenantIdAndWarehouseIdAndProductId(tenant,r.warehouseId(),r.productId()).orElseGet(Inventory::new);
    inv.tenantId=tenant;inv.warehouseId=r.warehouseId();inv.productId=r.productId();
    int next=inv.available+delta;
    if(next<0)throw new InsufficientStockException("Inventory adjustment would make available stock negative");
    inv.available=next;log.info("Adjusted inventory tenant={} warehouse={} product={} delta={} reason={}",tenant,r.warehouseId(),r.productId(),delta,r.reason());
    return toResponse(inventoryRepository.save(inv));
  }
  private InventoryResponse toResponse(Inventory i){return new InventoryResponse(i.id,i.warehouseId,i.productId,i.available,i.reserved,i.damaged,i.unsellable);}
}
