package com.lazycoder.article.util;

import com.lazycoder.article.event.OnRegistrationCompleteEvent;
import com.lazycoder.article.model.User;
import com.lazycoder.article.model.VerificationToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.mail.SimpleMailMessage;

import javax.servlet.http.HttpServletRequest;
import java.util.Locale;

public class CommonUtil {

	@Autowired
	private MessageSource messageSource;

	@Autowired
	private Environment env;

	public SimpleMailMessage constructEmailMessage(final OnRegistrationCompleteEvent event, final User user,
			final String token) {
		final String recipientAddress = user.getEmail();
		final String subject = "Registration Confirmation";
		final String confirmationUrl = event.getAppUrl() + "/registrationConfirm.html?token=" + token;
		// final String message = messages.getMessage("message.regSucc", null,
		// event.getLocale());
		// TODO: need to replace this message with locale for multiple language support.
		final String message = "You registered successfully. We will send you a confirmation message to your email account";
		final SimpleMailMessage email = new SimpleMailMessage();
		email.setTo(recipientAddress);
		email.setSubject(subject);
		email.setText(message + " \r\n" + confirmationUrl);

		// An example of how to use environment variable
		email.setFrom(env.getProperty("support.email"));
		// email.setFrom("testeverything25@gmail.com");
		return email;
	}

	public SimpleMailMessage constructResendVerificationTokenEmail(final String contextPath, final Locale locale,
			final VerificationToken newToken, final User user) {
		final String confirmationUrl = contextPath + "/registrationConfirm.html?token=" + newToken.getToken();
		final String message = messageSource.getMessage("message.resendToken", null, locale);
		return constructEmail("Resend Registration Token", message + " \r\n" + confirmationUrl, user);
	}

	public SimpleMailMessage constructResetTokenEmail(final String contextPath, final Locale locale, final String token,
			final User user) {
		final String url = contextPath + "/confirm/password/reset?id=" + user.getId() + "&token=" + token;
		final String message = messageSource.getMessage("message.resetPassword", null, locale);
		return constructEmail("Reset Password", message + " \r\n" + url, user);
	}

	private SimpleMailMessage constructEmail(String subject, String body, User user) {
		final SimpleMailMessage email = new SimpleMailMessage();
		email.setSubject(subject);
		email.setText(body);
		email.setTo(user.getEmail());
		email.setFrom(env.getProperty("support.email"));
		return email;
	}

}
