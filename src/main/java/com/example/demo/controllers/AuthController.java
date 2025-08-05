package com.example.demo.controllers;

import com.example.demo.config.TokenProvider;
import com.example.demo.dtos.ResetPasswordDto;
import com.example.demo.dtos.SignInDto;
import com.example.demo.dtos.SignUpDto;
import com.example.demo.dtos.SignUpResponse;
import com.example.demo.models.User;
import com.example.demo.repositories.UserRepository;
import com.example.demo.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;

@RestController
@RequestMapping("/auth")
public class AuthController {

    final private AuthService authService;
    final private AuthenticationManager authenticationManager;
    final private TokenProvider tokenService;

    public AuthController(AuthService authService, AuthenticationManager authenticationManager, TokenProvider tokenService) {

        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signUp(@RequestBody @Valid SignUpDto data) {
        User user = authService.signUp(data);
        String accessToken = authenticate(data.email(), data.password());
        SignUpResponse.UserSignUpResponse s = new SignUpResponse.UserSignUpResponse(user.getName(), user.getEmail(), accessToken);
        SignUpResponse signUpResponse = new SignUpResponse("success", s, accessToken);
        return ResponseEntity.ok(signUpResponse);
    }

    @PostMapping("/signin")
    public ResponseEntity<?> signIn(@RequestBody @Valid SignInDto data) {
        User user = authService.signIn(data.email(), data.password());
        String accessToken = authenticate(data.email(), data.password());
        SignUpResponse.UserSignUpResponse s = new SignUpResponse.UserSignUpResponse(user.getName(), user.getEmail(), accessToken);
        SignUpResponse signUpResponse = new SignUpResponse("success", s, accessToken);
        return ResponseEntity.ok(signUpResponse);
    }

    @PostMapping("/forgotPasswords")
    public ResponseEntity<?> forgetPassword(@RequestBody String email) {
        if (email == null || email.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST ,"Email is required");
        }
        authService.ForgetPassword(email);
        HashMap<String, String> response = new HashMap<>();
        response.put("statusMsg", "success");
        response.put("message", "Reset code sent to your email");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/verifyResetCode")
    public ResponseEntity<?> verify(@RequestBody String code) {
        if(authService.verify(code)) {
            HashMap<String, String> response = new HashMap<>();
            response.put("status", "success");
            return ResponseEntity.ok(response);
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST ,"Invalid verification code");
    }

    @PostMapping("/resetPassword")
    public ResponseEntity<?> resetPassword(@RequestBody @Valid ResetPasswordDto data) {
        if(authService.resetPassword(data.email(), data.newPassword())) {
            String token = authenticate(data.email(), data.newPassword());
            HashMap<String, String> response = new HashMap<>();
            response.put("token", token);
            return ResponseEntity.ok(response);
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST ,"error has occurred");
    }

    private String authenticate(String email, String password) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(email, password);
        var authUser = authenticationManager.authenticate(usernamePassword);
        return tokenService.generateAccessToken((User) authUser.getPrincipal());
    }
}
