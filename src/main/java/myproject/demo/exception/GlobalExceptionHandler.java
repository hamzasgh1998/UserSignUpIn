package myproject.demo.exception;



import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

            @ExceptionHandler(InvalidResetTokenException.class)
            public ResponseEntity<String> handleInvalidToken(InvalidResetTokenException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        }
}