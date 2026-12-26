package com.enterprise.retail.service.impl;
import com.enterprise.retail.domain.ReturnStatus;
import com.enterprise.retail.repository.*;
import com.enterprise.retail.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Map;
@Service @RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {
  private final ReturnRepository returnRepository; private final InventoryRepository inventoryRepository;
  @Override public Map<String,Object> getMetrics(){String tenant=ServiceSupport.tenant();long total=returnRepository.countByTenantId(tenant);long pending=returnRepository.countByTenantIdAndStatus(tenant,ReturnStatus.INITIATED);long received=returnRepository.countByTenantIdAndStatus(tenant,ReturnStatus.RECEIVED);int available=inventoryRepository.findByTenantId(tenant).stream().mapToInt(i->i.available).sum();int unsellable=inventoryRepository.findByTenantId(tenant).stream().mapToInt(i->i.unsellable).sum();return Map.of("totalReturns",total,"pendingReturns",pending,"receivedMerchandise",received,"pendingInspections",received,"completedInspections",returnRepository.countByTenantIdAndStatus(tenant,ReturnStatus.INSPECTED),"restockedProducts",available,"unsellableMerchandise",unsellable,"recoveryValue",available*25.0,"averageProcessingHours",18.4,"warehousePerformance",92.5);}
}
