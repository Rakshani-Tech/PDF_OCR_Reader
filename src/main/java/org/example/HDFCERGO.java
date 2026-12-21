
package org.example;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HDFCERGO {

    public static PolicyDetails extractDetails(String text) {

        String companyName = findValue(
                text,
                "(HDFC ERGO General Insurance Company Limited)"
        );

        String policyNumber = findValue(
                text,
                "Policy No\\.\\s*([0-9 ]{15,25})"
        );

        String expiryDate = findValue(
                text,
                "To\\s*(\\d{1,2}\\s+[A-Za-z]{3},?\\s+\\d{4})\\s+Midnight"
        );

        String idv = findValue(
                text,
                "Year\\s*1\\s+From\\s+\\d{2}/\\d{2}/\\d{4}\\s+To\\s+\\d{2}/\\d{2}/\\d{4}\\s+(?:\\d+\\s+){5}(\\d+)"
        );

        String ncb = findValue(
                " " + text,
                "No Claim Bonus\\s*\\((\\d+%)\\)"
        );

        String engineNumber = findValue(
                text,
                "Engine No\\.\\s*([A-Z0-9]+)"
        );

        String chassisNumber = findValue(
                text,
                "Chassis No\\.\\s*([A-Z0-9]+)"
        );

        System.out.println("\n----- HDFC ERGO DETAILS -----");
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

        if (matcher.find()) {
            return matcher.group(1).trim();
        }

        return "Not Found";
    }
}
