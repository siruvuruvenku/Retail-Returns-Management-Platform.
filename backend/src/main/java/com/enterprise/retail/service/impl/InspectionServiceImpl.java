package com.enterprise.retail.service.impl;
import com.enterprise.retail.domain.InspectionDocument;
import com.enterprise.retail.dto.request.InspectionRequest;
import com.enterprise.retail.dto.response.InspectionResponse;
import com.enterprise.retail.repository.InspectionRepository;
import com.enterprise.retail.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
@Service @RequiredArgsConstructor @Slf4j
public class InspectionServiceImpl implements InspectionService {
  private final InspectionRepository inspectionRepository;
  @Override public List<InspectionResponse> getInspections(){return inspectionRepository.findByTenantId(ServiceSupport.tenant()).stream().map(this::toResponse).toList();}
  @Override public InspectionResponse createInspection(InspectionRequest r){
    InspectionDocument doc=new InspectionDocument();doc.tenantId=ServiceSupport.tenant();doc.returnId=r.returnId();doc.inspector=r.inspector();doc.condition=r.condition().name();doc.notes=r.notes();doc.defects=r.defects()==null?List.of():r.defects();doc.evidenceUrls=r.evidenceUrls()==null?List.of():r.evidenceUrls();
    log.info("Created inspection tenant={} returnId={} condition={}",doc.tenantId,doc.returnId,doc.condition);
    return toResponse(inspectionRepository.save(doc));
  }
  private InspectionResponse toResponse(InspectionDocument d){return new InspectionResponse(d.id,d.returnId,d.inspector,com.enterprise.retail.domain.InspectionCondition.valueOf(d.condition),d.defects,d.evidenceUrls,d.notes,d.createdAt);}
}
