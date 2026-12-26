package com.enterprise.retail.controller;
import com.enterprise.retail.dto.request.*;
import com.enterprise.retail.dto.response.*;
import com.enterprise.retail.service.ReturnService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
@RestController @RequestMapping("/api/v1/returns") @RequiredArgsConstructor
public class ReturnController {
  private final ReturnService returnService;
  @GetMapping public ResponseEntity<PageResponse<ReturnResponse>> list(@RequestParam(defaultValue="0")int page,@RequestParam(defaultValue="20")int size){return ResponseEntity.ok(returnService.getReturns(page,size));}
  @GetMapping("/{id}") public ResponseEntity<ReturnResponse> get(@PathVariable UUID id){return ResponseEntity.ok(returnService.getReturn(id));}
  @PostMapping public ResponseEntity<ReturnResponse> create(@Valid @RequestBody CreateReturnRequest request){return ResponseEntity.status(HttpStatus.CREATED).body(returnService.createReturn(request));}
  @PostMapping("/{id}/transition") public ResponseEntity<ReturnResponse> transition(@PathVariable UUID id,@Valid @RequestBody TransitionReturnRequest request){return ResponseEntity.ok(returnService.transitionReturn(id,request.to()));}
}
