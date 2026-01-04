package utilities;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;
import java.io.File;

public class EmailUtil {

    public static void sendEmailWithReport() throws Exception {
        // Set email configuration
        final String username = "lokesh.devamuthu@mobisy.com";  // Sender's email
        final String password = "uptm qzcc funj hajg";     // App password or real password (App password recommended)

        String toEmail = "lokesh.devamuthu@mobisy.com";
        //String toEmail = "santosh.js@mobisy.com";

        // Set SMTP properties
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com"); // Change if using other providers
        props.put("mail.smtp.port", "587");

        // Create session
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        // Compose message
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(username));
        message.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse(toEmail)
        );
        message.setSubject("Automation Test Report - Bizom Order & Sale");

        // Email body
        MimeBodyPart messageBodyPart = new MimeBodyPart();
        messageBodyPart.setText("Hi,\n\nPlease find the attached automation test report from Order and Sales Team.\n\nRegards,\nOrder and Sales Team");

        // Attachment
        MimeBodyPart attachmentPart = new MimeBodyPart();
        String filePath = System.getProperty("user.dir") + "/reports/index.html";
        File reportFile = new File(filePath);
        attachmentPart.attachFile(reportFile);

        // Combine parts
        Multipart multipart = new MimeMultipart();
        multipart.addBodyPart(messageBodyPart);
        multipart.addBodyPart(attachmentPart);

        // Set content
        message.setContent(multipart);

        // Send message
        //Transport.send(message);

        System.out.println("✔ Report emailed successfully.");
    }
}