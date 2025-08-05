package com.example.demo.services;

import com.example.demo.config.TokenProvider;
import com.example.demo.dtos.SignUpDto;
import com.example.demo.models.PasswordResetToken;
import com.example.demo.models.User;
import com.example.demo.repositories.PasswordResetTokenRepository;
import com.example.demo.repositories.UserRepository;
import jakarta.validation.constraints.Email;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class AuthService implements UserDetailsService {

    final private UserRepository userRepository;
    final private PasswordResetTokenRepository passwordResetTokenRepository;

    public AuthService(UserRepository userRepository, PasswordResetTokenRepository passwordResetTokenRepository) {
        this.userRepository = userRepository;
        this.passwordResetTokenRepository = passwordResetTokenRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    public User signUp(SignUpDto data) throws ResponseStatusException {
        if (userRepository.existsByEmail(data.email())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST ,"email already exists");
        }
        if (!data.password().equals(data.rePassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST ,"Passwords do not match");
        }
        String encryptedPassword = new BCryptPasswordEncoder().encode(data.password());
        User user = new User(data.name(), data.email(), data.phone(), encryptedPassword, "user");
        return userRepository.save(user);
    }

    public User signIn(String email, String password) throws ResponseStatusException {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST ,"No user found");
        }
        return user;
    }

    public void ForgetPassword(String email) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST ,"No user found");
        }
        String code = generateCode();
        LocalDateTime expiry = LocalDateTime.now().plusMinutes(10);

        PasswordResetToken token = new PasswordResetToken(code, expiry, user.get_id(), false);

        passwordResetTokenRepository.save(token);

    }

    public boolean verify(String code) {
        List<PasswordResetToken> tokens = passwordResetTokenRepository.findPasswordResetTokensByCode(code);
        for (PasswordResetToken token : tokens) {
            if(code.equals(token.getCode()) && !token.isExpired()) {
                token.setVerified(true);
                return true;
            }
            if(token.isExpired()) {
                passwordResetTokenRepository.delete(token);
            }
        }
        return false;
    }

    public boolean resetPassword(String email, String newPassword) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST ,"No user found");
        }
        String encryptedPassword = new BCryptPasswordEncoder().encode(newPassword);
        List<PasswordResetToken> tokens = passwordResetTokenRepository.findPasswordResetTokensByUserId(user.get_id());
        for (PasswordResetToken token : tokens) {
            if(token.isVerified()){
                user.setPassword(encryptedPassword);
                userRepository.save(user);
                return true;
            }
        }
        return false;
    }

    private String generateCode() {
        return String.format("%06d", new Random().nextInt(999999));
    }

}
