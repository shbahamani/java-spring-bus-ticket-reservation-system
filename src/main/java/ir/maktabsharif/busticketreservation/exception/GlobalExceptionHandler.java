package ir.maktabsharif.busticketreservation.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserRegisterException.class)
    public ResponseEntity<ExceptionResponse> handleUserRegisterException
            (UserRegisterException e,
             HttpServletRequest req) {
        ExceptionResponse response = new ExceptionResponse();
        response.setMessage(e.getMessage());
        response.setPath(req.getRequestURI());
        response.setStatus(500);
        response.setTimestamp(Instant.now().toString());
        response.setError(HttpStatus.BAD_REQUEST.toString());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
