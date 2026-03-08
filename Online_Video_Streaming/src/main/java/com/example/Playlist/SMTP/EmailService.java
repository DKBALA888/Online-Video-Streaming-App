package com.example.Playlist.SMTP;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender emailSender;

    public void sendAccountCreationEmail(String toEmail) {
        
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("balamur1234n@gmail.com"); 
        message.setTo(toEmail); 
        message.setSubject("Account Created Successfully!");
        message.setText("You have successfully created an account in our video streaming app.");

       
        emailSender.send(message);
        System.out.println("Email sent successfully to " + toEmail);
    }
}
