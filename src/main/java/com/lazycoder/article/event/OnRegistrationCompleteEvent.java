package com.lazycoder.article.event;

import com.lazycoder.article.model.User;
import org.springframework.context.ApplicationEvent;

import java.util.Locale;

public class OnRegistrationCompleteEvent extends ApplicationEvent {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private User user;
	private String appUrl;
    private Locale locale;

	public OnRegistrationCompleteEvent(User user, String appUrl) {
		super(user);
		this.user = user;
		this.appUrl = appUrl;
		this.locale = Locale.US;
	}

	public OnRegistrationCompleteEvent( User user, String appUrl, Locale locale ) {
		super(user);
		this.user = user;
		this.appUrl = appUrl;
		this.locale = locale;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getAppUrl() {
		return appUrl;
	}

	public void setAppUrl(String appUrl) {
		this.appUrl = appUrl;
	}

	public Locale getLocale() {
		return locale;
	}

	public void setLocale(Locale locale) {
		this.locale = locale;
	}
}
