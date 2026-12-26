package com.enterprise.retail.common;
public final class TenantContext {
  private static final ThreadLocal<String> CURRENT = new ThreadLocal<>();
  public static void setTenant(String tenantId){CURRENT.set(tenantId);}
  public static String getTenant(){return CURRENT.get();}
  public static void clear(){CURRENT.remove();}
}
