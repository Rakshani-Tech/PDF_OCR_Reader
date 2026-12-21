
package org.example;

import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection = "insurance_details")

public class PolicyDetails {
    private String policyNumber;
    private String expiryDate;
    private String idvAmount;
    private String ncb;
    private String chassisNumber;
    private String engineNumber;
    private String insuranceCompany;

    public PolicyDetails() {
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getIdvAmount() {
        return idvAmount;
    }

    public void setIdvAmount(String idvAmount) {
        this.idvAmount = idvAmount;
    }

    public String getNcb() {
        return ncb;
    }

    public void setNcb(String ncb) {
        this.ncb = ncb;
    }

    public String getChassisNumber() {
        return chassisNumber;
    }

    public void setChassisNumber(String chassisNumber) {
        this.chassisNumber = chassisNumber;
    }

    public String getEngineNumber() {
        return engineNumber;
    }

    public void setEngineNumber(String engineNumber) {
        this.engineNumber = engineNumber;
    }

    public String getInsuranceCompany() {
        return insuranceCompany;
    }

    public void setInsuranceCompany(String insuranceCompany) {
        this.insuranceCompany = insuranceCompany;
    }
}
