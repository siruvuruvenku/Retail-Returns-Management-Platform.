package com.enterprise.retail.service;
import com.enterprise.retail.dto.request.ProductRequest;
import com.enterprise.retail.dto.response.*;
import java.util.UUID;
public interface ProductService {
  PageResponse<ProductResponse> getProducts(String search,int page,int size);
  ProductResponse getProduct(UUID id);
  ProductResponse createProduct(ProductRequest request);
  ProductResponse updateProduct(UUID id,ProductRequest request);
  void deleteProduct(UUID id);
}
