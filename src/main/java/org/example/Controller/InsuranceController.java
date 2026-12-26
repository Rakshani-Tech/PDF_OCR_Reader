package org.example.Controller;
import org.example.Main;
import org.example.PolicyDetails;
import org.example.Repository.InsuranceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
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
    @PostMapping("/upload")
    public ResponseEntity<?> uploadPolicy(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("Please upload a PDF file");
            }

            String fileName = file.getOriginalFilename();

            if (fileName == null || !fileName.toLowerCase().endsWith(".pdf")) {
                return ResponseEntity.badRequest().body("PDF files only allowed");
            }
            File folder = new File("E:\\PDF_OCR_Reader\\UploadedPDF");

            if (!folder.exists()) {
                folder.mkdirs();
            }

            File pdfFile = new File(folder, fileName);
            file.transferTo(pdfFile);
            PolicyDetails details = Main.processPDF(pdfFile);
            return ResponseEntity.ok(details);

        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body("Error processing PDF: " + e.getMessage());
        }
    }
}
