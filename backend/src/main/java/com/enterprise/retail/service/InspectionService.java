package com.enterprise.retail.service;
import com.enterprise.retail.dto.request.InspectionRequest;
import com.enterprise.retail.dto.response.InspectionResponse;
import java.util.List;
public interface InspectionService {
  List<InspectionResponse> getInspections();
  InspectionResponse createInspection(InspectionRequest request);
}
