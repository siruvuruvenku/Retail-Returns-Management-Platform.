package com.enterprise.retail.service;
import com.enterprise.retail.dto.request.StockAdjustmentRequest;
import com.enterprise.retail.dto.response.InventoryResponse;
import java.util.List;
public interface InventoryService {
  InventoryResponse addStock(StockAdjustmentRequest request);
  InventoryResponse removeStock(StockAdjustmentRequest request);
  InventoryResponse adjustStock(StockAdjustmentRequest request);
  List<InventoryResponse> getAllInventory();
}
