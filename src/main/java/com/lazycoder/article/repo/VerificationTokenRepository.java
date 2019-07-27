package com.lazycoder.article.repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.lazycoder.article.model.User;
import com.lazycoder.article.model.VerificationToken;

public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Long> {
	
	VerificationToken findByToken(String token);
	
	VerificationToken findByUser(User user);
}
