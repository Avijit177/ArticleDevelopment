package com.lazycoder.article.event;

import com.lazycoder.article.model.User;
import com.lazycoder.article.service.ArticleUserDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import javax.transaction.Transactional;
import java.util.UUID;

@Component
@Transactional
public class RegistrationCompleteEventListener implements ApplicationListener<OnRegistrationCompleteEvent> {

	@Autowired
	ArticleUserDetailService service;

	@Autowired
	private JavaMailSender mailSender;

	@Autowired
	private MessageSource messages;

	@Autowired
	private Environment env;

	@Override
	public void onApplicationEvent(OnRegistrationCompleteEvent event) {
		confirmRegistration(event);
	}

	public void confirmRegistration(OnRegistrationCompleteEvent event) {

		User user = event.getUser();
		final String token = UUID.randomUUID().toString();
		service.createVerificationTokenForUser(user, token);
		mailSender.send(constructEmailMessage(event, user, token));
	}

	private final SimpleMailMessage constructEmailMessage(final OnRegistrationCompleteEvent event, final User user,
                                                          final String token) {
		final String recipientAddress = user.getEmail();
		final String subject = "Registration Confirmation";
		final String confirmationUrl = event.getAppUrl() +"/registrationConfirm.html?token=" + token;
//		final String message = messages.getMessage("message.regSucc", null, event.getLocale());
//		TODO: need to replace this message with locale for multiple language support.
		final String message = "You registered successfully. We will send you a confirmation message to your email account";
		final SimpleMailMessage email = new SimpleMailMessage();
		email.setTo(recipientAddress);
		email.setSubject(subject);
		email.setText(message + " \r\n" + confirmationUrl);

		// An example of how to use environment variable
		email.setFrom(env.getProperty("support.email"));
		//email.setFrom("testeverything25@gmail.com");
		return email;
	}

}
