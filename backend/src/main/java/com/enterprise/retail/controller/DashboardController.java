package com.enterprise.retail.controller;
import com.enterprise.retail.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/v1/dashboard") @RequiredArgsConstructor
public class DashboardController {
  private final DashboardService dashboardService;
  @GetMapping("/metrics") public ResponseEntity<Map<String,Object>> metrics(){return ResponseEntity.ok(dashboardService.getMetrics());}
}
