package pkg.servic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/**
 * Sends emails (e.g. password-reset OTPs) through the SMTP server configured in application.properties.
 * Credentials come from environment variables, never from code.
 */
@Service
public class services {

	private static final Logger log = LoggerFactory.getLogger(services.class);

	private final JavaMailSender mailSender;
	private final String from;

	public services(JavaMailSender mailSender, @Value("${app.mail.from}") String from) {
		this.mailSender = mailSender;
		this.from = from;
	}

	/** Returns true if the email was handed to the mail server. */
	public boolean sendemail(String subject, String to, String msg) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom(from);
		message.setTo(to);
		message.setSubject(subject);
		message.setText(msg);
		try {
			mailSender.send(message);
			return true;
		} catch (MailException e) {
			log.error("Could not send email to {}: {}", to, e.getMessage());
			return false;
		}
	}
}
