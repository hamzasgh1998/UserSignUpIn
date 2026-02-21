package myproject.demo.repository;



import myproject.demo.model.PasswordResetToken;
import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.transaction.Transactional;


import java.util.Optional;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {
    Optional<PasswordResetToken> findByToken(String token);
   
    @Transactional
    void deleteByUserId(Long userId);
}