package com.enterprise.retail.config;
import com.enterprise.retail.domain.*;
import com.enterprise.retail.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.util.UUID;
@Configuration
public class DataSeeder {
  @Bean CommandLineRunner seed(TenantRepository tenants,ProductRepository products,InventoryRepository inventory,ReturnRepository returns){
    return args->{
      if(tenants.count()>0)return;
      Tenant north=new Tenant("NORTH","North Retail Group");tenants.save(north);
      Tenant west=new Tenant("WEST","West Commerce");tenants.save(west);
      UUID warehouse=UUID.randomUUID();
      Product p=new Product("NORTH","SKU-1001","Cordless Drill",new BigDecimal("129.99"));p.category="Tools";p.supplier="ProTools";p.barcode="100000000001";products.save(p);
      Inventory inv=new Inventory();inv.tenantId="NORTH";inv.warehouseId=warehouse;inv.productId=p.id;inv.available=75;inv.reserved=12;inv.damaged=5;inventory.save(inv);
      for(int i=0;i<8;i++) returns.save(new ReturnRequest("NORTH","RET-NORTH-"+(1000+i),i%2==0?"DAMAGED":"DEFECTIVE"));
      for(int i=0;i<4;i++) returns.save(new ReturnRequest("WEST","RET-WEST-"+(2000+i),"WRONG_SIZE"));
    };
  }
}
