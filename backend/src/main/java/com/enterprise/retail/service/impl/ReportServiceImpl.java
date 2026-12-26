package com.enterprise.retail.service.impl;
import com.enterprise.retail.repository.ReturnRepository;
import com.enterprise.retail.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Map;
@Service @RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {
  private final ReturnRepository returnRepository;
  @Override public Map<String,Object> getReport(String period){String tenant=ServiceSupport.tenant();return Map.of("period",period,"tenant",tenant,"totalReturns",returnRepository.countByTenantId(tenant),"format","CSV-ready","exportUrl","/api/v1/reports/export");}
  @Override public String exportCsv(){String tenant=ServiceSupport.tenant();return "reference,status,reason\n"+returnRepository.findAll().stream().filter(r->r.tenantId.equals(tenant)).map(r->r.reference+","+r.status+","+r.reason).reduce((a,b)->a+"\n"+b).orElse("");}
}
