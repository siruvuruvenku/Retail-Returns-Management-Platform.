package com.enterprise.retail.controller;
import com.enterprise.retail.dto.request.StockAdjustmentRequest;
import com.enterprise.retail.dto.response.InventoryResponse;
import com.enterprise.retail.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/inventory") @RequiredArgsConstructor
public class InventoryController {
  private final InventoryService inventoryService;
  @GetMapping public ResponseEntity<List<InventoryResponse>> list(){return ResponseEntity.ok(inventoryService.getAllInventory());}
  @PostMapping("/stock/add") public ResponseEntity<InventoryResponse> add(@Valid @RequestBody StockAdjustmentRequest request){return ResponseEntity.ok(inventoryService.addStock(request));}
  @PostMapping("/stock/remove") public ResponseEntity<InventoryResponse> remove(@Valid @RequestBody StockAdjustmentRequest request){return ResponseEntity.ok(inventoryService.removeStock(request));}
  @PostMapping("/adjust") public ResponseEntity<InventoryResponse> adjust(@Valid @RequestBody StockAdjustmentRequest request){return ResponseEntity.ok(inventoryService.adjustStock(request));}
}
