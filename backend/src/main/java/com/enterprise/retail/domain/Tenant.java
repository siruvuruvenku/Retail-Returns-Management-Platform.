package com.enterprise.retail.domain;
import jakarta.persistence.*;
import java.util.UUID;
@Entity @Table(name="tenants")
public class Tenant {
  @Id @GeneratedValue(strategy=GenerationType.UUID) public UUID id;
  @Column(unique=true,nullable=false) public String code;
  @Column(nullable=false) public String name;
  public String status="ACTIVE";
  protected Tenant(){}
  public Tenant(String code,String name){this.code=code;this.name=name;}
}
