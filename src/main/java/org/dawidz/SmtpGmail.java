package org.dawidz;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class SmtpGmail {
    private static final String SENDER = "dawidzawadzki@gmail.com";
    private static final String RECEIVER = "dawidzawadzki1@gmail.com";
    private static final String PASSWD = "";//fill with passowrd generated in google account-privacy

    public static void main(String[] args) throws Exception{
        Message message = new MimeMessage(getEmailSession());
        message.setFrom(new InternetAddress(SENDER));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(RECEIVER));
        message.setSubject("TESTOWY TEMAT");
        message.setText("Email wyslany z javy lol");
        Transport.send(message);
    }

    private static Session getEmailSession() throws Exception{
        return Session.getInstance(getGmailProperties(), new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SENDER, PASSWD);
            }
        });
    }

    private static Properties getGmailProperties() throws Exception{
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        return props;
    }
}