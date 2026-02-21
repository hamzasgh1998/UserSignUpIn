package myproject.demo.service;



import myproject.demo.dto.ForgotPasswordRequest;
import myproject.demo.dto.ResetPasswordRequest;
import myproject.demo.model.PasswordResetToken;
import myproject.demo.model.User;
import myproject.demo.exception.InvalidResetTokenException;
import myproject.demo.repository.PasswordResetTokenRepository;
import myproject.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PasswordResetService {

    private final UserRepository userRepository;
    private final PasswordResetTokenRepository tokenRepository;
   
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;
    
    
    
    

public void forgotPassword(String email) {
    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    tokenRepository.deleteByUserId(user.getId());

    String token = UUID.randomUUID().toString();

    PasswordResetToken resetToken = new PasswordResetToken();
    resetToken.setUser(user);
    resetToken.setToken(token);
    resetToken.setExpiresAt(LocalDateTime.now().plusMinutes(15));

    tokenRepository.save(resetToken);

    emailService.sendPasswordResetEmail(user.getEmail(), token);
}

    public void resetPassword(ResetPasswordRequest request) {
        PasswordResetToken resetToken = tokenRepository.findByToken(request.getToken())
                .orElseThrow(() -> new InvalidResetTokenException("Invalid token"));

        if (resetToken.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new InvalidResetTokenException("Token expired");
        }

        User user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        tokenRepository.delete(resetToken);
    }




}