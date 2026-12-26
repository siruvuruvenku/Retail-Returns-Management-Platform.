package com.enterprise.retail.common;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import java.io.IOException;
@Component @Order(1)
public class TenantFilter implements Filter {
  @Override public void doFilter(ServletRequest request,ServletResponse response,FilterChain chain)throws IOException,ServletException{
    HttpServletRequest req=(HttpServletRequest)request;
    String tenant=req.getHeader("X-Tenant-ID");
    if(tenant!=null&&!tenant.isBlank()) TenantContext.setTenant(tenant);
    try{chain.doFilter(request,response);}finally{TenantContext.clear();}
  }
}
