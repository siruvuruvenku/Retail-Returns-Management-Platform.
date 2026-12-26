package com.enterprise.retail.controller;
import com.enterprise.retail.dto.request.DispositionRequest;
import com.enterprise.retail.dto.response.DispositionResponse;
import com.enterprise.retail.service.DispositionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/dispositions") @RequiredArgsConstructor
public class DispositionController {
  private final DispositionService dispositionService;
  @PostMapping("/recommend") public ResponseEntity<DispositionResponse> recommend(@Valid @RequestBody DispositionRequest request){return ResponseEntity.ok(dispositionService.recommend(request));}
}
