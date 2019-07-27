package com.lazycoder.article.event;

import com.lazycoder.article.model.User;
import com.lazycoder.article.service.ArticleUserDetailService;
import com.lazycoder.article.util.CommonUtil;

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
	private CommonUtil commonUtil;

	@Override
	public void onApplicationEvent(OnRegistrationCompleteEvent event) {
		confirmRegistration(event);
	}

	public void confirmRegistration(OnRegistrationCompleteEvent event) {

		User user = event.getUser();
		final String token = UUID.randomUUID().toString();
		service.createAndSaveVerificationTokenForUser(user, token);
		mailSender.send(commonUtil.constructEmailMessage(event, user, token));
	}


}
