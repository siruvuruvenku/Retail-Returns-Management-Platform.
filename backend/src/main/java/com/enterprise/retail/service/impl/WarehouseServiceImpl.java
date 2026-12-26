package com.enterprise.retail.service.impl;
import com.enterprise.retail.service.*;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class WarehouseServiceImpl implements WarehouseService {
  @Override public List<Map<String,Object>> getWarehouses(){String tenant=ServiceSupport.tenant();return List.of(Map.of("id","WH-001","tenantId",tenant,"name","Central Distribution","capacityPercent",78),Map.of("id","WH-002","tenantId",tenant,"name","Regional Hub","capacityPercent",64));}
}
