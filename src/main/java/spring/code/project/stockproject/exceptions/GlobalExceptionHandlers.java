package spring.code.project.stockproject.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import spring.code.project.stockproject.advice.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandlers {


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleResourceNotFoundException(ResourceNotFoundException e) {
        ApiError apiError = ApiError.builder()
                .status(HttpStatus.valueOf(404))
                .message(e.getMessage())
                .build();
        return ResponseEntityBuilder(apiError);
    }

    private ResponseEntity<ApiResponse<?>> ResponseEntityBuilder(ApiError apiError) {
        return new ResponseEntity<>(
                new ApiResponse<>(apiError),
                apiError.getStatus()
        );
    }
    @ExceptionHandler(DuplicateElementFound.class)
    public ResponseEntity<ApiResponse<?>> handleDuplicateElementFound(DuplicateElementFound e) {
        ApiError apiError = ApiError.builder()
                .status(HttpStatus.valueOf(400))
                .message(e.getMessage())
                .build();
        return ResponseEntityBuilder(apiError);
    }
}
