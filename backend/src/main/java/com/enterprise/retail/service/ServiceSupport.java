package com.enterprise.retail.service;
import com.enterprise.retail.common.TenantContext;
import com.enterprise.retail.common.ApiExceptionHandler.BadRequestException;
public final class ServiceSupport {
  public static String tenant(){
    String tenant=TenantContext.getTenant();
    if(tenant==null||tenant.isBlank()) throw new BadRequestException("X-Tenant-ID header is required");
    return tenant;
  }
}
