package com.example.notification.service;

import com.example.notification.dto.PaymentEvent;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendEmail(PaymentEvent event) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom("thammanboinavamshi@gmail.com"); // MUST MATCH username
        message.setTo("thammanboinavamshi@gmail.com");
        message.setSubject("Order Payment Status : " + event.getStatus());

        message.setText(
                "Order ID : " + event.getOrderId() + "\n" +
                        "Product  : " + event.getProduct() + "\n" +
                        "Quantity : " + event.getQuantity() + "\n" +
                        "Status   : " + event.getStatus()
        );

        mailSender.send(message);

        System.out.println("📧 REAL EMAIL SENT for Order " + event.getOrderId());
    }
}
