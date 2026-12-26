package com.enterprise.retail.dto.request;
import jakarta.validation.constraints.*;
import com.enterprise.retail.domain.InspectionCondition;
public record DispositionRequest(@NotNull InspectionCondition condition,@PositiveOrZero Double recoveryValue,@Size(max=500) String reason){}
