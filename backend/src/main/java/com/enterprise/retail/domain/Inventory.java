package com.enterprise.retail.domain;
import jakarta.persistence.*;
import java.util.UUID;
@Entity @Table(name="inventory",uniqueConstraints=@UniqueConstraint(columnNames={"tenant_id","warehouse_id","product_id"}))
public class Inventory {
  @Id @GeneratedValue(strategy=GenerationType.UUID) public UUID id;
  @Column(name="tenant_id",nullable=false) public String tenantId;
  @Column(name="warehouse_id",nullable=false) public UUID warehouseId;
  @Column(name="product_id",nullable=false) public UUID productId;
  public int available; public int reserved; public int damaged; public int unsellable;
  @Version public long version;
}
