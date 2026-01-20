package service;
import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

public class EmailService {
    public static void sendBrochure(String toEmail) {
        try {
            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");

            Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication("yourmail@gmail.com", "app_password");
                    }
                });

            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress("yourmail@gmail.com"));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            msg.setSubject("EV Bike Brochure");
            msg.setText("Thank you for your interest in our EV Bikes!");

            Transport.send(msg);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
