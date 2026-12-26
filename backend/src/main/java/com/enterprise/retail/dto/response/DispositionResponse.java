package com.enterprise.retail.dto.response;
public record DispositionResponse(String tenant,String recommendedDisposition,double recoveryEstimate,String explanation){}
