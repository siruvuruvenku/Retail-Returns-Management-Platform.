package com.enterprise.retail.repository;
import com.enterprise.retail.domain.Product;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ProductRepository extends JpaRepository<Product,UUID>{
 Page<Product> findByTenantIdAndNameContainingIgnoreCase(String tenantId,String name,Pageable pageable);
 Optional<Product> findByTenantIdAndSku(String tenantId,String sku);
}
