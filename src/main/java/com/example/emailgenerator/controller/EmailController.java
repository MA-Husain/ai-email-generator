package com.example.emailgenerator.controller;

import com.example.emailgenerator.dto.EmailRequest;
import com.example.emailgenerator.dto.EmailResponse;
import com.example.emailgenerator.service.EmailService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
public class EmailController {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailController.class);
    
    private final EmailService emailService;
    
    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }
    
    @PostMapping("/generate")
    public ResponseEntity<EmailResponse> generateEmail(@Valid @RequestBody EmailRequest request) {
        logger.info("Received email generation request for: {}", request.getRecipientName());
        
        EmailResponse response = emailService.generateEmail(request);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Email Template Generator Service is running!");
    }
}

