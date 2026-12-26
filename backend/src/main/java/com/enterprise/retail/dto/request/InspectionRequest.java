package com.enterprise.retail.dto.request;
import com.enterprise.retail.domain.InspectionCondition;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.*;
public record InspectionRequest(@NotNull UUID returnId,@NotBlank String inspector,@NotNull InspectionCondition condition,@Size(max=1000) String notes,List<String> defects,List<String> evidenceUrls){}
