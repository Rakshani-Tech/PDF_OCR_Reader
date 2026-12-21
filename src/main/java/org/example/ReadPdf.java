
/*package org.example;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class ReadPdf {

    public static void main(String[] args) {

        File pdfFile = new File("Input/documents.pdf");

        File outputFolder = new File("Output");

        if (!pdfFile.exists()) {
            System.out.println("PDF file not found!");
            return;
        }

        if (!outputFolder.exists()) {
            outputFolder.mkdirs();
        }

        Tesseract tesseract = new Tesseract();

        tesseract.setDatapath(
                "C:\\Program Files\\Tesseract-OCR\\tessdata"
        );

        tesseract.setLanguage("eng");

        StringBuilder extractedText = new StringBuilder();

        try (PDDocument document = PDDocument.load(pdfFile)) {

            PDFRenderer renderer = new PDFRenderer(document);

            int totalPages = document.getNumberOfPages();

            System.out.println("Total Pages: " + totalPages);

            for (int i = 0; i < totalPages; i++) {

                BufferedImage image =
                        renderer.renderImageWithDPI(i, 400);

                String pageText = tesseract.doOCR(image);

                extractedText.append(pageText);
                extractedText.append("\n");

            }

            File outputFile =
                    new File(outputFolder, "documents.txt");

            Files.write(
                    outputFile.toPath(),
                    extractedText.toString().getBytes(StandardCharsets.UTF_8)
            );

            System.out.println("PDF Reading Completed!");
            System.out.println("Text saved in Output/documents.txt");

        } catch (IOException | TesseractException e) {

            e.printStackTrace();
        }
    }
}*/

