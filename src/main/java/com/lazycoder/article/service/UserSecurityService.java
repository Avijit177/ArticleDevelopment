package com.lazycoder.article.service;

import com.lazycoder.article.model.PasswordResetToken;
import com.lazycoder.article.model.User;
import com.lazycoder.article.repo.PasswordResetTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Arrays;

import static com.lazycoder.article.util.Constant.TOKEN_EXPIRED;
import static com.lazycoder.article.util.Constant.TOKEN_INVALID;

public class UserSecurityService implements InterfaceUserSecurityService {

    @Autowired
    private PasswordResetTokenRepository passwordResetTokenRepository;

    @Override
    public String validatePasswordResetToken(long id, String token) {
        final PasswordResetToken passwordResetToken = passwordResetTokenRepository.findByToken(token);
        if(passwordResetToken == null || passwordResetToken.getUser().getId()!= id){
            return TOKEN_INVALID;
        }

        if ((passwordResetToken.getExpiryDate().getTime() - System.currentTimeMillis()) <= 0) {
            passwordResetTokenRepository.delete(passwordResetToken);
            return TOKEN_EXPIRED;
        }

//   ---- These lines are needed when your url or methods are secured as you need password change privileges

        final User user = passwordResetToken.getUser();
        final Authentication auth = new UsernamePasswordAuthenticationToken(user, null, Arrays.asList(new SimpleGrantedAuthority("CHANGE_PASSWORD_PRIVILEGE")));
        SecurityContextHolder.getContext().setAuthentication(auth);
        return null;
    }
}
