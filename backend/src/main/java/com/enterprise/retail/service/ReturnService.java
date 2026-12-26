package com.enterprise.retail.service;
import com.enterprise.retail.domain.ReturnStatus;
import com.enterprise.retail.dto.request.CreateReturnRequest;
import com.enterprise.retail.dto.response.*;
import java.util.UUID;
public interface ReturnService {
  PageResponse<ReturnResponse> getReturns(int page,int size);
  ReturnResponse getReturn(UUID id);
  ReturnResponse createReturn(CreateReturnRequest request);
  ReturnResponse transitionReturn(UUID id,ReturnStatus to);
}
