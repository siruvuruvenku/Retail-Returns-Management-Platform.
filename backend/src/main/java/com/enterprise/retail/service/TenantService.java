package com.enterprise.retail.service;
import com.enterprise.retail.dto.request.TenantRequest;
import com.enterprise.retail.dto.response.TenantResponse;
import java.util.List;
public interface TenantService {List<TenantResponse> getTenants();TenantResponse createTenant(TenantRequest request);}
