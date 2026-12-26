package com.enterprise.retail.dto.response;
import com.enterprise.retail.domain.InspectionCondition;
import java.time.Instant;
import java.util.*;
public record InspectionResponse(String id,UUID returnId,String inspector,InspectionCondition condition,List<String> defects,List<String> evidenceUrls,String notes,Instant createdAt){}
