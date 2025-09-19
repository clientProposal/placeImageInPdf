package com.demo;

import com.itextpdf.kernel.pdf.*;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.kernel.pdf.xobject.PdfFormXObject;
import com.itextpdf.kernel.pdf.xobject.PdfImageXObject;
import com.itextpdf.layout.Canvas;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import com.itextpdf.pdfcleanup.PdfCleanUpLocation;
import com.itextpdf.pdfcleanup.PdfCleanUpTool;
import com.itextpdf.pdfcleanup.CleanUpProperties;
import com.itextpdf.kernel.geom.Rectangle;
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.colors.ColorConstants;

import java.io.IOException;
import java.util.*;

public class App {

    public static void insertImageIntoPDF(String name, int width, int height) {
        try {
            PdfDocument pdfDoc = new PdfDocument(
                    new PdfWriter(System.getProperty("user.dir") + "/src/main/resources/output/" + name + ".pdf"));
            PdfPage newPage = pdfDoc.addNewPage(pdfDoc.getNumberOfPages() + 1);
            PdfCanvas canvas = new PdfCanvas(newPage);
            ImageData imageData = ImageDataFactory
                    .create(System.getProperty("user.dir") + "/src/main/resources/" + name + ".jpg");
            canvas.addImageAt(imageData, width, height, true);
            pdfDoc.close();
        } catch (Exception e) {
        }

    }

    public static void main(String[] args) {
        insertImageIntoPDF(args[0], Integer.parseInt(args[1]), Integer.parseInt(args[2]));
    }
}
