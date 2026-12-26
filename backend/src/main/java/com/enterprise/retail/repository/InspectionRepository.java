package com.enterprise.retail.repository;
import com.enterprise.retail.domain.InspectionDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
public interface InspectionRepository extends MongoRepository<InspectionDocument,String>{
  List<InspectionDocument> findByTenantId(String tenantId);
}
