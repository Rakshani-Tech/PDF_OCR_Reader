
package org.example;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ICICILombard {

    public static PolicyDetails extractDetails(String text) {

        String companyName = findValue(
                text,
                "(ICICI Lombard General Insurance Company Limited)"
        );

        String policyNumber = findValue(
                text,
                "Policy No\\s*\\.?\\s*:?\\s*([0-9/]+)"
        );

        String expiryDate = findValue(
                text,
                "Period of Insurance\\s*:\\s*.*?to\\s*Midnight of\\s*(\\w{3}\\s+\\d{2},\\s*\\d{4})"
        );

        String idv = findValue(
                text,
                "Vehicle IDV[\\s\\S]*?\\b(\\d+)\\s+0\\s+0\\s+0\\s+0\\s+\\d+"
        );

        String ncb = findValue(
                text,
                "No Claim Bonus\\s+(\\d+%)"
        );

        String engineNumber = findValue(
                text,
                "\\b(\\d{14})\\b"
        );

        String chassisNumber = findChassisNumber(text);

        System.out.println("\n===== ICICI LOMBARD DETAILS =====");
        System.out.println("Company Name : " + companyName);
        System.out.println("Policy Number : " + policyNumber);
        System.out.println("Expiry Date : " + expiryDate);
        System.out.println("IDV : " + idv);
        System.out.println("NCB : " + ncb);
        System.out.println("Engine Number : " + engineNumber);
        System.out.println("Chassis Number : " + chassisNumber);

        PolicyDetails policy = new PolicyDetails();

        policy.setInsuranceCompany(companyName);
        policy.setPolicyNumber(policyNumber);
        policy.setExpiryDate(expiryDate);
        policy.setIdvAmount(idv);
        policy.setNcb(ncb);
        policy.setEngineNumber(engineNumber);
        policy.setChassisNumber(chassisNumber);

        return policy;
    }

    private static String findValue(String text, String regex) {

        Pattern pattern = Pattern.compile(
                regex,
                Pattern.CASE_INSENSITIVE | Pattern.MULTILINE
        );

        Matcher matcher = pattern.matcher(text);

        if (matcher.find() && matcher.groupCount() >= 1) {
            return matcher.group(1).trim();
        }

        return "Not Found";
    }

    private static String findChassisNumber(String text) {

        Pattern labelPattern = Pattern.compile(
                "Chassis\\s*(?:No\\.?|Number)",
                Pattern.CASE_INSENSITIVE
        );

        Matcher labelMatcher = labelPattern.matcher(text);

        while (labelMatcher.find()) {

            int start = labelMatcher.end();
            int end = Math.min(start + 300, text.length());

            String nearbyText = text.substring(start, end);

            Pattern valuePattern = Pattern.compile(
                    "(?<![A-Z0-9])([A-Z0-9]{17})(?![A-Z0-9])",
                    Pattern.CASE_INSENSITIVE
            );

            Matcher valueMatcher = valuePattern.matcher(nearbyText);

            if (valueMatcher.find()) {
                return valueMatcher.group(1).toUpperCase();
            }
        }

        return "Not Found";
    }
}
