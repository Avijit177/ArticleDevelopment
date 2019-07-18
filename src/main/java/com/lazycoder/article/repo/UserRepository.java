package com.lazycoder.article.repo;

import com.lazycoder.article.model.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository {
    User findByEmail(String email);
}
