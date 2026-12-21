
package org.example;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Generali {

    public static PolicyDetails extractDetails(String text) {

        // Insurance Company
        String insuranceCompany = findValue(
                text,
                "(?i)(Generali Central Insurance Company Limited)"
        );

        // Policy Number
        String policyNumber = findValue(
                text,
                "(?i)Policy\\s*No\\.?\\s*:\\s*(\\d+/\\d+/\\d+/\\d+/MTP/\\d+)"
        );

        // Expiry Date
        String expiryDate = findValue(
                text,
                "(?i)Period of Insurance\\s*:\\s*From[\\s\\S]*?To\\s*Midnight of\\s*(\\d{2}/\\d{2}/\\d{4})"
        );

        // IDV Amount
        String idvAmount = "Not Found";

        String[] lines = text.split("\n");

        for (int i = 0; i < lines.length; i++) {

            if (lines[i].contains("TotalIDV")) {

                if (i + 1 < lines.length) {

                    String nextLine = lines[i + 1];

                    String[] values = nextLine.split("\\s+");

                    for (String value : values) {

                        if (value.matches("[\\d,]+\\.\\d{2}")) {
                            idvAmount = value;
                        }
                    }
                }
            }
        }

        // NCB
        String ncb = findValue(
                text,
                "(?i)Renewal NCB %\\s*(\\d+%)"
        );

        // Chassis Number
        String chassisNumber = findValue(
                text,
                "(?i)Chassis No\\s+(MZ[A-Z0-9]+)"
        );

        // Engine Number
        String engineNumber = findValue(
                text,
                "(?i)Engine No\\s+(D4[A-Z0-9]+)"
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
