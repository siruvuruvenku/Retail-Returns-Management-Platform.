package com.enterprise.retail.dto.request;
import jakarta.validation.constraints.NotNull;
import com.enterprise.retail.domain.ReturnStatus;
public record TransitionReturnRequest(@NotNull ReturnStatus to){}
