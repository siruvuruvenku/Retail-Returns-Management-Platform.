package com.enterprise.retail.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;
@Entity @Table(name="products",uniqueConstraints=@UniqueConstraint(columnNames={"tenant_id","sku"}))
public class Product {
  @Id @GeneratedValue(strategy=GenerationType.UUID) public UUID id;
  @Column(name="tenant_id",nullable=false) public String tenantId;
  @Column(nullable=false) public String sku;
  @Column(nullable=false) public String name;
  public String barcode; public String rfid; public String category; public String supplier;
  @Column(precision=19,scale=2) public BigDecimal price;
  protected Product(){}
  public Product(String tenantId,String sku,String name,BigDecimal price){this.tenantId=tenantId;this.sku=sku;this.name=name;this.price=price;}
}
