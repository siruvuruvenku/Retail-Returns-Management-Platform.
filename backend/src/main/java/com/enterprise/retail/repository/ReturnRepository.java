package com.enterprise.retail.repository;
import com.enterprise.retail.domain.ReturnStatus;
import com.enterprise.retail.domain.ReturnRequest;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ReturnRepository extends JpaRepository<ReturnRequest,UUID>{
 Page<ReturnRequest> findByTenantId(String tenantId,Pageable pageable);
 Optional<ReturnRequest> findByTenantIdAndId(String tenantId,UUID id);
 Optional<ReturnRequest> findByTenantIdAndReference(String tenantId,String reference);
 long countByTenantId(String tenantId);
 long countByTenantIdAndStatus(String tenantId,ReturnStatus status);
}
