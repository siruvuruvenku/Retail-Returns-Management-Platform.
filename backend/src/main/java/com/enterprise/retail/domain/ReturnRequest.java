package com.enterprise.retail.domain;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
@Entity @Table(name="return_requests")
public class ReturnRequest {
  @Id @GeneratedValue(strategy=GenerationType.UUID) public UUID id;
  @Column(name="tenant_id",nullable=false) public String tenantId;
  @Column(unique=true,nullable=false) public String reference;
  @Column(nullable=false) public String reason;
  @Enumerated(EnumType.STRING)
  @Column(nullable=false) public ReturnStatus status=ReturnStatus.INITIATED;
  public Instant createdAt=Instant.now();
  public Instant updatedAt=Instant.now();
  public String customerId; public String warehouseId;
  protected ReturnRequest(){}
  public ReturnRequest(String tenantId,String reference,String reason){this.tenantId=tenantId;this.reference=reference;this.reason=reason;}
}
