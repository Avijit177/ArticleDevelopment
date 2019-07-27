package com.lazycoder.article.repo;

import com.lazycoder.article.model.PasswordResetToken;
import com.lazycoder.article.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken,Long> {
    PasswordResetToken findByToken(String token);
    PasswordResetToken findByUser(User user);
}
