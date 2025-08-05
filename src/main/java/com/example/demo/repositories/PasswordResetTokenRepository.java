package com.example.demo.repositories;

import com.example.demo.models.PasswordResetToken;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PasswordResetTokenRepository extends MongoRepository<PasswordResetToken, String> {
    List<PasswordResetToken> findPasswordResetTokensByCode(String code);

    List<PasswordResetToken> findPasswordResetTokensByUserId(String userId);
}
