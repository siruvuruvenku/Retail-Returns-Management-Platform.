package com.enterprise.retail.controller;
import com.enterprise.retail.dto.request.TenantRequest;
import com.enterprise.retail.dto.response.TenantResponse;
import com.enterprise.retail.service.TenantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/tenants") @RequiredArgsConstructor
public class TenantController {
  private final TenantService tenantService;
  @GetMapping public ResponseEntity<List<TenantResponse>> all(){return ResponseEntity.ok(tenantService.getTenants());}
  @PostMapping public ResponseEntity<TenantResponse> create(@Valid @RequestBody TenantRequest request){return ResponseEntity.status(HttpStatus.CREATED).body(tenantService.createTenant(request));}
}
