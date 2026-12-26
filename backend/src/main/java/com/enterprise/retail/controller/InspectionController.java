package com.enterprise.retail.controller;
import com.enterprise.retail.dto.request.InspectionRequest;
import com.enterprise.retail.dto.response.InspectionResponse;
import com.enterprise.retail.service.InspectionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/inspections") @RequiredArgsConstructor
public class InspectionController {
  private final InspectionService inspectionService;
  @GetMapping public ResponseEntity<List<InspectionResponse>> list(){return ResponseEntity.ok(inspectionService.getInspections());}
  @PostMapping public ResponseEntity<InspectionResponse> create(@Valid @RequestBody InspectionRequest request){return ResponseEntity.status(HttpStatus.CREATED).body(inspectionService.createInspection(request));}
}
