
package org.example;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class IFFCOTokio {

    private static String findValue(String text, String regex) {

        Pattern pattern = Pattern.compile(
                regex,
                Pattern.CASE_INSENSITIVE | Pattern.MULTILINE
        );

        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return matcher.group(1).trim();
        }

        return "Not Found";
    }

    public static PolicyDetails extractDetails(String text) {

        String company = findValue(
                text,
                "(IFFCO[- ]TOKIO\\s+GENERAL\\s+INSURANCE\\s+CO\\.?\\s*LTD\\.?)"
        );

        Pattern policyPattern = Pattern.compile(
                "Policy\\s*#:\\s*([A-Z0-9-]+\\s+[A-Z0-9]+)\\s+Policy\\s*#?\\s*([A-Z0-9]+)",
                Pattern.CASE_INSENSITIVE
        );

        Matcher policyMatcher = policyPattern.matcher(text);

        String policyNumber = "Not Found";

        if (policyMatcher.find()) {
            policyNumber = policyMatcher.group(1).trim()
                    + " " + policyMatcher.group(2).trim();
        }

        String expiryDate = findValue(
                text,
                "Midnight\\s+On\\s+(\\d{2}/\\d{2}/\\d{4})"
        );

        String idv = findValue(
                text,
                "Package\\s+([\\d,]+\\.\\d{2})\\s+Non Electrical Accessories"
        );

        String ncb = findValue(
                text,
                "No Claim Bonus Discount\\s*\\(\\s*(\\d+%)\\s*\\)"
        );

        // Engine number extraction
        String engineNumber = findValue(
                text,
                "\\b(\\d[A-Z]{2}\\d{4})\\b"
        );

        // Chassis number extraction
        String chassisNumber = findValue(
                text,
                "Chassis No\\.?[\\s\\S]{0,200}?\\b([A-Z0-9]{15,})\\b"
        );

        // Create PolicyDetails Object
        PolicyDetails policy = new PolicyDetails();

        policy.setInsuranceCompany(company);
        policy.setPolicyNumber(policyNumber);
        policy.setExpiryDate(expiryDate);
        policy.setIdvAmount(idv);
        policy.setNcb(ncb);
        policy.setEngineNumber(engineNumber);
        policy.setChassisNumber(chassisNumber);

        return policy;
    }
}
