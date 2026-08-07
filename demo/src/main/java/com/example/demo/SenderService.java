package com.example.demo;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;

import jakarta.mail.internet.MimeMessage;

@Service

public class SenderService {

    private final JavaMailSender javaMailSender;

    private final TemplateEngine templateEngine;

    public SenderService(JavaMailSender javaMailSender, TemplateEngine templateEngine) {
        this.javaMailSender = javaMailSender;
        this.templateEngine = templateEngine;
    }

    public void sendEmail() throws Exception {
        
         String html = templateEngine.process("index", null);

         MimeMessage message = javaMailSender.createMimeMessage();

         MimeMessageHelper helper = new MimeMessageHelper(message);

         helper.setTo("example@gmail.com");
            helper.setSubject("Test Email");
            helper.setText(html, true);

            javaMailSender.send(message);
    }


    
}
