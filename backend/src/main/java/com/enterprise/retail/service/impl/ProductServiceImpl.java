package com.enterprise.retail.service.impl;
import com.enterprise.retail.common.ApiExceptionHandler.*;
import com.enterprise.retail.domain.Product;
import com.enterprise.retail.dto.request.ProductRequest;
import com.enterprise.retail.dto.response.*;
import com.enterprise.retail.repository.ProductRepository;
import com.enterprise.retail.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf.slf.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;
@Service @RequiredArgsConstructor @Slf4j
public class ProductServiceImpl implements ProductService {
  private final ProductRepository productRepository;
  @Override
  public PageResponse<ProductResponse> getProducts(String search,int page,int size){
    String tenant=ServiceSupport.tenant();
    Page<Product> result=productRepository.findByTenantIdAndNameContainingIgnoreCase(tenant,search,PageRequest.of(page,size,Sort.by("name")));
    return PageResponse.from(result.map(this::toResponse));
  }
  @Override public ProductResponse getProduct(UUID id){return toResponse(findOwned(id));}
  @Override @Transactional
  public ProductResponse createProduct(ProductRequest r){
    String tenant=ServiceSupport.tenant();
    productRepository.findByTenantIdAndSku(tenant,r.sku()).ifPresent(p->{throw new DuplicateResourceException("A product with SKU "+r.sku()+" already exists");});
    Product p=new Product(tenant,r.sku(),r.name(),r.price());apply(p,r);log.info("Created product sku={} tenant={}",r.sku(),tenant);
    return toResponse(productRepository.save(p));
  }
  @Override @Transactional
  public ProductResponse updateProduct(UUID id,ProductRequest r){
    Product p=findOwned(id);apply(p,r);return toResponse(productRepository.save(p));
  }
  @Override @Transactional
  public void deleteProduct(UUID id){productRepository.delete(findOwned(id));}
  private Product findOwned(UUID id){return productRepository.findById(id).filter(p->p.tenantId.equals(ServiceSupport.tenant())).orElseThrow(()->new ResourceNotFoundException("Product "+id+" not found"));}
  private void apply(Product p,ProductRequest r){p.sku=r.sku();p.name=r.name();p.barcode=r.barcode();p.rfid=r.rfid();p.category=r.category();p.supplier=r.supplier();p.price=r.price();}
  private ProductResponse toResponse(Product p){return new ProductResponse(p.id,p.sku,p.name,p.barcode,p.rfid,p.category,p.supplier,p.price);}
}
