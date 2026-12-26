package com.enterprise.retail.repository;
import com.enterprise.retail.domain.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface InventoryRepository extends JpaRepository<Inventory,UUID>{
 List<Inventory> findByTenantId(String tenantId);
 Optional<Inventory> findByTenantIdAndWarehouseIdAndProductId(String tenantId,UUID warehouseId,UUID productId);
}
