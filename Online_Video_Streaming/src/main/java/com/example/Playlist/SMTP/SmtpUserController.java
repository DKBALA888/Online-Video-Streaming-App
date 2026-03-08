package com.example.Playlist.SMTP;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/smtp")
public class SmtpUserController {

    private final EmailService emailService;

    @Autowired
    public SmtpUserController(EmailService emailService) {
        this.emailService = emailService;
    }

    
    @PostMapping("/sendAccountCreatedEmail")
    public int sendAccountCreatedEmail(@RequestParam String email) {
        emailService.sendAccountCreationEmail(email); 
        return 1;
    }
}
