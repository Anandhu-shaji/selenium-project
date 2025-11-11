package com.nopcommerce.demo.utils;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import java.io.File;
import java.util.Properties;

public class EmailUtil {

    public static void sendEmailWithAttachment( String attachmentPath) {
        String toEmail = "hello.sampleusers@gmail.com";
        String subject = "Automation Test Report - nopCommerce";
        String messageBody = "Hi Team,\n\nPlease find attached the latest automation test report.\n\nRegards,\nAutomation Team";
        final String senderEmail = "hello.sampleusers@gmail.com";
        final String password = "roavwdthaokomxlv"; // use App Password if Gmail 2FA is on
        //SMTP Server properties
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        //Create session with Authentication
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, password);
            }
        });
        //session.setDebug(true);

        try {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(senderEmail));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            msg.setSubject(subject);

            // Email body
            MimeBodyPart messagePart = new MimeBodyPart();
            messagePart.setText(messageBody);

            // Attachment
            MimeBodyPart attachmentPart = new MimeBodyPart();
            attachmentPart.attachFile(new File(attachmentPath));
            //Combine Email body and attachment part
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(messagePart);
            multipart.addBodyPart(attachmentPart);

            msg.setContent(multipart);

            Transport.send(msg);
            System.out.println(" Email sent successfully with attachment: " + attachmentPath);

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to send email: " + e.getMessage());
        }
    }
}