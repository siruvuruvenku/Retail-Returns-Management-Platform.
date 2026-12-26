package com.enterprise.retail.controller;
import com.enterprise.retail.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/v1/warehouses") @RequiredArgsConstructor
public class WarehouseController {
  private final WarehouseService warehouseService;
  @GetMapping public ResponseEntity<List<Map<String,Object>>> list(){return ResponseEntity.ok(warehouseService.getWarehouses());}
}
