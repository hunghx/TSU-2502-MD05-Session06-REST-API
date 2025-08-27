package ra.edu.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ra.edu.model.dto.DataResponse;
import ra.edu.model.entity.Product;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice // để đánh dấu đây là lớp xử lý ngoại lệ toàn cục
public class GlobalExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<DataResponse<Object>> handleNotFoundException(NotFoundException ex) {
        return new ResponseEntity<>(DataResponse.builder()
                .success(false)
                .message(ex.getMessage())
                .data(null)
                .error("NOT_FOUND")
                .timestamp(LocalDateTime.now())
                .build(), HttpStatus.NOT_FOUND); // 404
    }
    // hibernate exception
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<DataResponse<Object>> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getFieldErrors().forEach(err->errors.put(err.getField(), err.getDefaultMessage()));
        return new ResponseEntity<>(DataResponse.builder()
                .success(false)
                .message("Validation error")
                .data(null)
                .error(errors)
                .timestamp(LocalDateTime.now())
                .build(), HttpStatus.BAD_REQUEST); // 400
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<DataResponse<Object>> handleRuntimeException(RuntimeException ex) {
        return new ResponseEntity<>(DataResponse.builder()
                .success(false)
                .message(ex.getMessage())
                .data(null)
                .error("INTERNAL_SERVER_ERROR")
                .timestamp(LocalDateTime.now())
                .build(), HttpStatus.INTERNAL_SERVER_ERROR); // 500
    }
}
