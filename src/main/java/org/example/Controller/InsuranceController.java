package org.example.Controller;

import org.example.PolicyDetails;
import org.example.Repository.InsuranceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/insurance")
public class InsuranceController {
    private  final InsuranceRepository insuranceRepository;
    public  InsuranceController(InsuranceRepository insuranceRepository){
        this.insuranceRepository=insuranceRepository;
    }
    @PostMapping
    public ResponseEntity<PolicyDetails> saveInsurance(@RequestBody PolicyDetails policyDetails){
        PolicyDetails savedDetails= insuranceRepository.save(policyDetails);
        return  new ResponseEntity<>(savedDetails, HttpStatus.CREATED);
    }
    // Save multiple records
    @PostMapping("/bulk")
    public ResponseEntity<List<PolicyDetails>> saveAllInsurance(
            @RequestBody List<PolicyDetails> policyList) {

        List<PolicyDetails> savedList =
                insuranceRepository.saveAll(policyList);

        return new ResponseEntity<>(savedList, HttpStatus.CREATED);
    }
}
