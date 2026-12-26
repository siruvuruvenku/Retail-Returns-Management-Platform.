package com.enterprise.retail.service.impl;
import com.enterprise.retail.common.ApiExceptionHandler.*;
import com.enterprise.retail.domain.*;
import com.enterprise.retail.dto.request.CreateReturnRequest;
import com.enterprise.retail.dto.response.*;
import com.enterprise.retail.repository.ReturnRepository;
import com.enterprise.retail.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.*;
@Service @RequiredArgsConstructor @Slf4j
public class ReturnServiceImpl implements ReturnService {
  private final ReturnRepository returnRepository;
  @Override public PageResponse<ReturnResponse> getReturns(int page,int size){
    Page<ReturnRequest> result=returnRepository.findByTenantId(ServiceSupport.tenant(),PageRequest.of(page,size,Sort.by("createdAt").descending()));
    return PageResponse.from(result.map(this::toResponse));
  }
  @Override public ReturnResponse getReturn(UUID id){
    return toResponse(returnRepository.findByTenantIdAndId(ServiceSupport.tenant(),id).orElseThrow(()->new ResourceNotFoundException("Return "+id+" not found")));
  }
  @Override @Transactional
  public ReturnResponse createReturn(CreateReturnRequest r){
    String tenant=ServiceSupport.tenant();
    String reference="RET-"+tenant.toUpperCase(Locale.ROOT)+"-"+System.currentTimeMillis();
    ReturnRequest entity=new ReturnRequest(tenant,reference,r.reason());entity.customerId=r.customerId();entity.warehouseId=r.warehouseId();
    entity.status=ReturnStatus.INITIATED;log.info("Created return reference={} tenant={}",reference,tenant);
    return toResponse(returnRepository.save(entity));
  }
  @Override @Transactional
  public ReturnResponse transitionReturn(UUID id,ReturnStatus to){
    ReturnRequest r=returnRepository.findByTenantIdAndId(ServiceSupport.tenant(),id).orElseThrow(()->new ResourceNotFoundException("Return "+id+" not found"));
    if(!isValidTransition(r.status,to))throw new BadRequestException("Invalid return transition from "+r.status+" to "+to);
    r.status=to;r.updatedAt=Instant.now();return toResponse(returnRepository.save(r));
  }
  private boolean isValidTransition(ReturnStatus from,ReturnStatus to){
    return switch(from){case INITIATED->to==ReturnStatus.AUTHORIZED;case AUTHORIZED->to==ReturnStatus.RECEIVED;case RECEIVED->to==ReturnStatus.IDENTIFIED;case IDENTIFIED->to==ReturnStatus.INSPECTED;case INSPECTED->to==ReturnStatus.SORTED;case SORTED->to==ReturnStatus.DISPOSITIONED;case DISPOSITIONED->to==ReturnStatus.CLOSED;case CLOSED->false;};
  }
  private ReturnResponse toResponse(ReturnRequest r){return new ReturnResponse(r.id,r.reference,r.reason,r.status,r.customerId,r.warehouseId,r.createdAt,r.updatedAt);}
}
