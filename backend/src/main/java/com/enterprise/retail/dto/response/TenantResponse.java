package com.enterprise.retail.dto.response;
import java.util.UUID;
public record TenantResponse(UUID id,String code,String name,String status){}
