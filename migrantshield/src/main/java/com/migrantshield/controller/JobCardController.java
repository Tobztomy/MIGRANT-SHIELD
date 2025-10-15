package com.migrantshield.controller;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.itextpdf.text.Chunk;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.migrantshield.entity.JobDetails;
import com.migrantshield.entity.Migrant;
import com.migrantshield.entity.MigrantCard;
import com.migrantshield.service.MigrantCardService;
import com.migrantshield.service.MigrantService;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class JobCardController {
	@Autowired
    private MigrantCardService migrantCardService;
	@Autowired
    private MigrantService migrantService;
	
	@GetMapping("/approveCard")
	public String generateAndStorePdf(@RequestParam Long cardId) {
		 MigrantCard card = null;
	    try {
	    	
	    	card = migrantCardService.getCardById(cardId);
	        if (card == null) return "redirect:/job/contractor/requests"; // handle null

	        // Generate PDF in memory
	        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
	        com.itextpdf.text.Document document = new com.itextpdf.text.Document();
	        com.itextpdf.text.pdf.PdfWriter.getInstance(document, baos);

	        document.open();
	        
	     // Header with border
	        Font boldFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
	        PdfPTable headerTable = new PdfPTable(2);
	        headerTable.setWidthPercentage(100);
	        headerTable.setWidths(new float[]{4, 0});

	     // Left side: heading text centered
	        PdfPCell leftCell = new PdfPCell();
	       
	        leftCell.setBorderWidthBottom(2f);
	        leftCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
	        leftCell.setHorizontalAlignment(Element.ALIGN_CENTER); // center horizontally
	        leftCell.setPaddingBottom(10f);
	        leftCell.setPaddingTop(5f);

	        // Add centered paragraphs
	        Paragraph govText = new Paragraph("Government of India", boldFont);
	        govText.setAlignment(Element.ALIGN_CENTER);
	        Paragraph idText = new Paragraph("Migrant Worker ID Card", boldFont);
	        idText.setAlignment(Element.ALIGN_CENTER);

	        leftCell.addElement(govText);
	        leftCell.addElement(idText);

	        headerTable.addCell(leftCell);


	        // Right side: logo (optional)
	        PdfPCell rightCell = new PdfPCell();
	       
	        rightCell.setBorderWidthBottom(2f);
	        rightCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	        rightCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
	       
	        headerTable.addCell(rightCell);

	        document.add(headerTable);
	        document.add(Chunk.NEWLINE);
	        document.add(new Paragraph(" "));
	        document.add(new Paragraph(" "));
	        Migrant m = card.getMigrant();
	        if (m.getPhoto() != null && !m.getPhoto().isEmpty()) {
	            try {
	                // Construct full file path
	                String uploadDir = new File("").getAbsolutePath() + "/uploads";
	                String photoPath = uploadDir + "/" + m.getPhoto();

	                // Load image
	                Image photo = Image.getInstance(photoPath);
	                photo.scaleToFit(100, 100);
	                photo.setAlignment(Element.ALIGN_CENTER);
	                document.add(photo);
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }
	        // Add card details
	        long displayId = 1540000 + card.getCardId();
	        
	        document.add(new Paragraph("Employee No: " + displayId));
	        document.add(new Paragraph("Migrant Name: " + card.getMigrant().getName()));
	        
	       
	        String fullAddress = m.getLocation() + ", " + m.getDistrict() + ", " + m.getState();
	        document.add(new Paragraph("Address: " + fullAddress));
	        
	        JobDetails job = card.getJob();
	        document.add(new Paragraph("Job Type: " + job.getJobDescription()));
	        document.add(new Paragraph("Job Duration: " + job.getJobStartDate()+" to "+job.getJobEndDate()));


	        document.add(new Paragraph("Contractor Name: " + card.getContractor().getName()));
	        
	        document.add(new Paragraph("Aadhaar Number: " + card.getMigrant().getAadhaarNo()));
	        
	        
	        
	        document.add(new Paragraph("Status: " + card.getCardStatus()));
	        document.add(new Paragraph("Generated on: " + java.time.LocalDate.now()));
	        document.add(new Paragraph("Issued By: " + card.getMigrant().getPoliceStation().getName()+" Station"));
	        document.close();

	        // Save PDF bytes to entity
	        card.setPdfFile(baos.toByteArray());
	        migrantCardService.saveCard(card);
	        migrantCardService.approveCard(cardId);

	        m.setStatus("employed");
	        migrantService.updateMigrant(m);
	        
	        Long stationId = card.getMigrant().getPoliceStation().getId();
	        return "redirect:/migrantCardsByStation?stationId=" + stationId;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    // Redirect back to cards list
	    return "redirect:/job/contractor/requests" ;
	}

	 @GetMapping("/rejectCard")
	    public String rejectCard(@RequestParam("cardId") Long cardId) {
	        migrantCardService.rejectCard(cardId);
	        MigrantCard card = migrantCardService.getCardById(cardId);
	        Migrant m = card.getMigrant();
	        m.setStatus("Rejected");   // or any status you want
	        migrantService.updateMigrant(m);
	        Long stationId = card.getMigrant().getPoliceStation().getId();
	        return "redirect:/migrantCardsByStation?stationId=" + stationId;
	    }
	 
	@GetMapping("/downloadPdf")
	public void downloadPdf(@RequestParam Long cardId, HttpServletResponse response) {
	    try {
	        MigrantCard card = migrantCardService.getCardById(cardId);
	        if (card == null || card.getPdfFile() == null) return;

	        response.setContentType("application/pdf");
	        response.setHeader("Content-Disposition", "inline; filename=JobCard_" + cardId + ".pdf");
	        response.getOutputStream().write(card.getPdfFile());
	        response.getOutputStream().flush();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

}
