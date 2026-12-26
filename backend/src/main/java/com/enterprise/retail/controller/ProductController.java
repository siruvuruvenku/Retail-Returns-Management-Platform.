package com.enterprise.retail.controller;
import com.enterprise.retail.dto.request.ProductRequest;
import com.enterprise.retail.dto.response.*;
import com.enterprise.retail.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
@RestController @RequestMapping("/api/v1/products") @RequiredArgsConstructor
public class ProductController {
  private final ProductService productService;
  @GetMapping
  public ResponseEntity<PageResponse<ProductResponse>> list(@RequestParam(defaultValue="")String search,@RequestParam(defaultValue="0")int page,@RequestParam(defaultValue="20")int size){
    return ResponseEntity.ok(productService.getProducts(search,page,size));
  }
  @GetMapping("/{id}") public ResponseEntity<ProductResponse> get(@PathVariable UUID id){return ResponseEntity.ok(productService.getProduct(id));}
  @PostMapping public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request){return ResponseEntity.status(HttpStatus.CREATED).body(productService.createProduct(request));}
  @PutMapping("/{id}") public ResponseEntity<ProductResponse> update(@PathVariable UUID id,@Valid @RequestBody ProductRequest request){return ResponseEntity.ok(productService.updateProduct(id,request));}
  @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable UUID id){productService.deleteProduct(id);return ResponseEntity.noContent().build();}
}
