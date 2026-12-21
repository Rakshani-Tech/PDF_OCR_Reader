
package org.example;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NewIndia {

    public static PolicyDetails extractDetails(String text) {

        // Company Name
        String insuranceCompany = findValue(
                text,
                "(?i)(THE NEW INDIA ASSURANCE CO\\. LTD\\.[\\s\\S]*?Government of India Undertaking)"
        );

        // Policy Number
        String policyNumber = findValue(
                text,
                "(?i)Policy\\s*No\\.?\\s*:\\s*(\\d+)"
        );

        // Expiry Date
        String expiryDate = findValue(
                text,
                "(?i)Period of cover\\s+\\d{2}/\\d{2}/\\d{4}\\s+\\d{2}:\\d{2}:\\d{2}\\s+[AP]M\\s+to\\s+(\\d{2}/\\d{2}/\\d{4})"
        );

        // IDV Amount
        String idvAmount = findValue(
                text,
                "(?i)INSURED DECLARED VALUE\\s*\\(in Rs\\)[\\s\\S]*?Total Value\\s+(\\d+)"
        );

        // NCB
        String ncb = "0%";

        // Chassis Number
        String chassisNumber = findValue(
                text,
                "(?i)Chassis no\\.?/Engine Number\\s*([A-Z0-9]+/[A-Z0-9]+)"
        );

        // Engine Number
        String engineNumber = findValue(
                text,
                "(?i)Chassis no\\.?/Engine Number\\s*[A-Z0-9]+/[A-Z0-9]+\\s+([A-Z0-9]+)"
        );

        // Create PolicyDetails Object
        PolicyDetails policy = new PolicyDetails();

        policy.setInsuranceCompany(insuranceCompany);
        policy.setPolicyNumber(policyNumber);
        policy.setExpiryDate(expiryDate);
        policy.setIdvAmount(idvAmount);
        policy.setNcb(ncb);
        policy.setChassisNumber(chassisNumber);
        policy.setEngineNumber(engineNumber);

        return policy;
    }

    private static String findValue(String text, String regex) {

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return matcher.group(1).trim();
        }

        return "Not Found";
    }
}
