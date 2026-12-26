package com.enterprise.retail.service.impl;
import com.enterprise.retail.common.ApiExceptionHandler.*;
import com.enterprise.retail.domain.Tenant;
import com.enterprise.retail.dto.request.TenantRequest;
import com.enterprise.retail.dto.response.TenantResponse;
import com.enterprise.retail.repository.TenantRepository;
import com.enterprise.retail.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@Service @RequiredArgsConstructor
public class TenantServiceImpl implements TenantService {
  private final TenantRepository tenantRepository;
  @Override public List<TenantResponse> getTenants(){return tenantRepository.findAll().stream().map(t->new TenantResponse(t.id,t.code,t.name,t.status)).toList();}
  @Override public TenantResponse createTenant(TenantRequest r){if(tenantRepository.findByCode(r.code().toUpperCase()).isPresent())throw new DuplicateResourceException("Tenant code already exists");Tenant t=new Tenant(r.code().toUpperCase(),r.name());t=tenantRepository.save(t);return new TenantResponse(t.id,t.code,t.name,t.status);}
}
