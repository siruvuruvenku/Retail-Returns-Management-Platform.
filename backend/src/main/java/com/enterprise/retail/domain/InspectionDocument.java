package com.enterprise.retail.domain;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
import java.util.*;
@Document("inspection_records")
public class InspectionDocument {
  @Id public String id;
  public String tenantId; public UUID returnId; public String inspector; public String condition;
  public List<String> defects=new ArrayList<>(); public List<String> evidenceUrls=new ArrayList<>(); public String notes;
  public Instant createdAt=Instant.now();
}
