
package org.example;

import java.io.File;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.text.PDFTextStripper;

public class Main {

    public static void main(String[] args) {

        List<PolicyDetails> policyList = new ArrayList<>();

        // Generali PDF
        PolicyDetails generali = readPDF(
                "E:\\PDF_OCR_Reader\\Input\\Generali.pdf",
                "Generali"
        );
        if (generali != null) {
            policyList.add(generali);
        }

        // Liberty PDF
        PolicyDetails liberty = readPDF(
                "E:\\PDF_OCR_Reader\\Input\\liberty.pdf",
                "Liberty"
        );
        if (liberty != null) {
            policyList.add(liberty);
        }

        // New India PDF
        PolicyDetails newIndia = readPDF(
                "E:\\PDF_OCR_Reader\\Input\\newIndia.pdf",
                "New India"
        );
        if (newIndia != null) {
            policyList.add(newIndia);
        }

        // IFFCO-TOKIO PDF
        PolicyDetails iffco = readPDF(
                "E:\\PDF_OCR_Reader\\Input\\IFFCO-TOKIO.pdf",
                "IFFCO-TOKIO"
        );
        if (iffco != null) {
            policyList.add(iffco);
        }

        // HDFC ERGO PDF
        PolicyDetails hdfc = readPDF(
                "E:\\PDF_OCR_Reader\\Input\\HDFC.pdf",
                "HDFC ERGO"
        );
        if (hdfc != null) {
            policyList.add(hdfc);
        }

        // ICICI Lombard PDF
        PolicyDetails icici = readPDF(
                "E:\\PDF_OCR_Reader\\Input\\ICICI.pdf",
                "ICICI Lombard"
        );
        if (icici != null) {
            policyList.add(icici);
        }

        System.out.println("\nTotal Policy Records: " + policyList.size());

        System.out.println("\n===== ALL POLICY DETAILS =====");

        for (PolicyDetails policy : policyList) {

            System.out.println("Insurance Company : " + policy.getInsuranceCompany());
            System.out.println("Policy Number : " + policy.getPolicyNumber());
            System.out.println("Expiry Date : " + policy.getExpiryDate());
            System.out.println("IDV Amount : " + policy.getIdvAmount());
            System.out.println("NCB : " + policy.getNcb());
            System.out.println("Engine Number : " + policy.getEngineNumber());
            System.out.println("Chassis Number : " + policy.getChassisNumber());

            System.out.println("----------------------------");
        }
    }

    public static PolicyDetails readPDF(String filePath, String company) {

        File pdfFile = new File(filePath);

        if (!pdfFile.exists()) {
            System.out.println(company + " PDF file not found!");
            return null;
        }

        Tesseract tesseract = new Tesseract();

        tesseract.setDatapath(
                "C:\\Program Files\\Tesseract-OCR\\tessdata"
        );

        tesseract.setLanguage("eng");

        try (PDDocument document = PDDocument.load(pdfFile)) {

            // Read normal PDF text
            PDFTextStripper stripper = new PDFTextStripper();

            String pdfText = stripper.getText(document);

            // OCR Setup
            PDFRenderer renderer = new PDFRenderer(document);

            StringBuilder ocrText = new StringBuilder();

            // OCR all PDF pages
            for (int page = 0; page < document.getNumberOfPages(); page++) {

                BufferedImage image = renderer.renderImageWithDPI(page, 400);

                String pageText = tesseract.doOCR(image);

                ocrText.append(pageText).append("\n");
            }

            // Combine PDF text and OCR text
            String allText = pdfText + "\n" + ocrText.toString();

            // Extract respective insurer details
            PolicyDetails policy = null;

            if (company.equals("Generali")) {

                policy = Generali.extractDetails(allText);

            } else if (company.equals("Liberty")) {

                policy = Liberty.extractDetails(allText);

            } else if (company.equals("New India")) {

                policy = NewIndia.extractDetails(allText);

            } else if (company.equals("IFFCO-TOKIO")) {

                policy = IFFCOTokio.extractDetails(allText);

            } else if (company.equals("HDFC ERGO")) {

                policy = HDFCERGO.extractDetails(allText);

            } else if (company.equals("ICICI Lombard")) {

                policy = ICICILombard.extractDetails(allText);
            }

            System.out.println("===== " + company + " =====");

            return policy;

        } catch (IOException | TesseractException e) {

            System.out.println("Error reading " + company + " PDF");
            e.printStackTrace();

            return null;
        }
    }
    public static PolicyDetails processPDF(File pdfFile) throws Exception {

        Tesseract tesseract = new Tesseract();

        tesseract.setDatapath(
                "C:\\Program Files\\Tesseract-OCR\\tessdata"
        );

        tesseract.setLanguage("eng");

        StringBuilder allText = new StringBuilder();

        try (PDDocument document = PDDocument.load(pdfFile)) {

            // Step 1: Read normal PDF text
            PDFTextStripper stripper = new PDFTextStripper();

            String pdfText = stripper.getText(document);

            allText.append(pdfText);

            // Step 2: OCR Setup
            PDFRenderer renderer = new PDFRenderer(document);

            // Step 3: Read all PDF pages using OCR
            for (int page = 0; page < document.getNumberOfPages(); page++) {

                BufferedImage image =
                        renderer.renderImageWithDPI(page, 400);

                String pageText = tesseract.doOCR(image);

                allText.append("\n").append(pageText);
            }
        }

        // Step 4: Combine extracted text
        String text = allText.toString();

        // Step 5: Identify Insurance Company
        PolicyDetails policy = null;

        if (text.contains("Generali")) {

            policy = Generali.extractDetails(text);

        } else if (text.contains("Liberty")) {

            policy = Liberty.extractDetails(text);

        } else if (text.contains("New India")) {

            policy = NewIndia.extractDetails(text);

        } else if (text.contains("IFFCO-TOKIO")) {

            policy = IFFCOTokio.extractDetails(text);

        } else if (text.contains("HDFC ERGO")) {

            policy = HDFCERGO.extractDetails(text);

        } else if (text.contains("ICICI Lombard")) {

            policy = ICICILombard.extractDetails(text);
        }

        // Step 6: Return extracted details
        if (policy == null) {
            throw new Exception("Insurance company not identified");
        }

        return policy;
    }

}
