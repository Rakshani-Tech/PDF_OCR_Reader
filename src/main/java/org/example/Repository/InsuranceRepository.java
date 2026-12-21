package org.example.Repository;
import org.example.PolicyDetails;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface InsuranceRepository extends MongoRepository<PolicyDetails, String> {

}
