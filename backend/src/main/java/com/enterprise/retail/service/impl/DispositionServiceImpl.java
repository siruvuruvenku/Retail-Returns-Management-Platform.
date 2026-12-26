package com.enterprise.retail.service.impl;
import com.enterprise.retail.dto.request.DispositionRequest;
import com.enterprise.retail.dto.response.DispositionResponse;
import com.enterprise.retail.service.*;
import org.springframework.stereotype.Service;
@Service
public class DispositionServiceImpl implements DispositionService {
  @Override public DispositionResponse recommend(DispositionRequest r){String action=switch(r.condition()){case NEW,LIKE_NEW->"RESTOCK";case DAMAGED->"REFURBISH";case DEFECTIVE->"RETURN_TO_VENDOR";case UNSALABLE->"RECYCLE";};return new DispositionResponse(ServiceSupport.tenant(),action,r.recoveryValue()==null?0:r.recoveryValue(),"Recommendation based on condition and estimated recovery value.");}
}
