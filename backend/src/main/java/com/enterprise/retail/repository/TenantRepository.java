package com.enterprise.retail.repository;
import com.enterprise.retail.domain.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface TenantRepository extends JpaRepository<Tenant,UUID>{Optional<Tenant> findByCode(String code);}
