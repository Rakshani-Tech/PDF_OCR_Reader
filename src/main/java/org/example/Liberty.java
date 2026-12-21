
package org.example;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Liberty {

    private static String findValue(String text, String regex) {
        Matcher matcher = Pattern.compile(regex).matcher(text);

        if (matcher.find()) {
            if (matcher.groupCount() >= 1) {
                return matcher.group(1).trim();
            } else {
                return matcher.group().trim();
            }
        }

        return "Not Found";
    }
    public static PolicyDetails extractDetails(String text) {

        String company = findValue(text,
                "(LIBERTY GENERAL INSURANCE LIMITED)");

        String policyNumber = findValue(text,
                "(?i)Policy\\s*(?:No\\.?|Number)\\s*[:\\-]?\\s*([A-Z0-9]+)");

        String expiryDate = findValue(text,
                "To Midnight of\\s*(\\d{2}/\\d{2}/\\d{4})");
        String idvAmount = findValue(text,
                "IDV Of Vehicle\\s+Trailers[\\s\\S]*?\\n\\s*1\\s+([\\d,]+\\.\\d{2})");

        String engineNumber = findValue(text,
                "M20ANB\\w+");
        String chassisNumber = "Not Found";

        Pattern chassisPattern = Pattern.compile(
                "(?s)MBJABBAA\\s*([\\d~\\s]+)"
        );

        Matcher chassisMatcher = chassisPattern.matcher(text);

        if (chassisMatcher.find()) {
            chassisNumber = "MBJABBAA" +
                    chassisMatcher.group(1).replaceAll("\\s+", "");
        }
        String ncb = findValue(text,
                "No claim bonus\\s*(\\d+%)");

        // IDV will be extracted separately after checking
        // the actual extracted IDV amount text.


        PolicyDetails policy = new PolicyDetails();

        policy.setInsuranceCompany(company);
        policy.setPolicyNumber(policyNumber);
        policy.setExpiryDate(expiryDate);
        policy.setIdvAmount(idvAmount);
        policy.setNcb(ncb);
        policy.setChassisNumber(chassisNumber);
        policy.setEngineNumber(engineNumber);

        return policy;
    }
}
