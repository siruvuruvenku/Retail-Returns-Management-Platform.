package com.enterprise.retail.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public record TenantRequest(@NotBlank @Size(max=50) String code,@NotBlank @Size(max=255) String name){}
