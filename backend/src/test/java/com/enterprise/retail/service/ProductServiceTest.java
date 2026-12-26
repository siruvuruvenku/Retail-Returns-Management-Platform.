package com.enterprise.retail.service;
import com.enterprise.retail.common.TenantContext;
import com.enterprise.retail.domain.Product;
import com.enterprise.retail.dto.request.ProductRequest;
import com.enterprise.retail.repository.ProductRepository;
import com.enterprise.retail.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.*;
import org.springframework.data.domain.*;
import java.math.BigDecimal;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class ProductServiceTest {
  private ProductRepository repository;
  private ProductServiceImpl service;
  @BeforeEach void setUp(){repository=mock(ProductRepository.class);service=new ProductServiceImpl(repository);TenantContext.setTenant("NORTH");}
  @AfterEach void tearDown(){TenantContext.clear();}
  @Test void createsProductAndReturnsDto(){
    when(repository.findByTenantIdAndSku("NORTH","SKU-1")).thenReturn(Optional.empty());
    when(repository.save(any(Product.class))).thenAnswer(i->{Product p=i.getArgument(0);p.id=UUID.randomUUID();return p;});
    var result=service.createProduct(new ProductRequest("SKU-1","Test Product","",null,"Tools","Supplier",new BigDecimal("10")));
    assertEquals("SKU-1",result.sku());
  }
  @Test void tenantIsIncludedInProductQuery(){
    when(repository.findByTenantIdAndNameContainingIgnoreCase(eq("NORTH"),eq(""),any(Pageable.class))).thenReturn(Page.empty());
    service.getProducts("",0,20);
    verify(repository).findByTenantIdAndNameContainingIgnoreCase(eq("NORTH"),eq(""),any(Pageable.class));
  }
}
