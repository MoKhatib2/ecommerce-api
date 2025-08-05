package com.example.demo.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document("passwordResets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PasswordResetToken {
    @Id
    private String _id;

    private String code;

    private LocalDateTime expiresAt;

    private String userId;

    private boolean verified;

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }

    public PasswordResetToken(String code, LocalDateTime expiresAt, String userId, boolean verified) {
        this.code = code;
        this.expiresAt = expiresAt;
        this.userId = userId;
        this.verified = verified;
    }
}
