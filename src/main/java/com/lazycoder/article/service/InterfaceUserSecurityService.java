package com.lazycoder.article.service;

public interface InterfaceUserSecurityService {
    String validatePasswordResetToken(long id, String token);
}
