package com.lazycoder.article.service;

import com.lazycoder.article.model.PasswordResetToken;
import com.lazycoder.article.model.User;
import com.lazycoder.article.dto.UserDto;
import com.lazycoder.article.model.VerificationToken;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Optional;

public interface InterfaceUserDetailsService extends UserDetailsService {
    //User registerNewUserAccount(UserDto accountDto) throws UserAlreadyExistException;
	
	User registerNewUser(UserDto accountDto);

    User getUser(String verificationToken);

    void saveRegisteredUser(User user);

    void deleteUser(User user);

    void createAndSaveVerificationTokenForUser(User user, String token);

    VerificationToken getVerificationToken(String VerificationToken);

    VerificationToken generateNewVerificationToken(String token);

    void createPasswordResetTokenForUser(User user, String token);

    User findUserByEmail(String email);

    PasswordResetToken getPasswordResetToken(String token);

    User getUserByPasswordResetToken(String token);

    //TODO : need to understand what does it do
    Optional<User> getUserByID(long id);

    void changeUserPassword(User user, String password);

    boolean checkIfValidOldPassword(User user, String oldPassword);

    String validateVerificationToken(String token);

    String generateQRUrl(User user) throws UnsupportedEncodingException;

    User updateUser2FA(boolean use2FA);

    List<String> getUsersFromSessionRegistry();

}
