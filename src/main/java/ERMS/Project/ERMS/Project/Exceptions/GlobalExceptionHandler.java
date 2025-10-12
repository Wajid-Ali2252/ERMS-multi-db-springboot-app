package ERMS.Project.ERMS.Project.Exceptions;

import ERMS.Project.ERMS.Project.Dto.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {




    @ExceptionHandler({
            UserNotFoundException.class,
            CityNotFoundException.class,
            RoleNotFoundException.class
    })
    public ResponseEntity<ApiResponse<Object>> handleNotFoundErrors(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error("Not Found", List.of(ex.getMessage())));
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleDataIntegrityViolation(RuntimeException ex)
    {
        return  ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("Email already Exist",List.of(ex.getMessage())));
    }

    @ExceptionHandler(InvalidUsernameAndPassword.class)
    public ResponseEntity<ApiResponse<Object>> invalidUsernameAndPassword(RuntimeException ex)
    {
        return  ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("Invalid Username and Password Please try again",List.of(ex.getMessage())));
    }



    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationErrors(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());  

        return ResponseEntity.badRequest().body(
                ApiResponse.error("Validation failed", errors)
        );
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeneralException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                ApiResponse.error("Something went wrong", List.of(ex.getMessage()))
        );
    }

//     product Errors

    @ExceptionHandler(CategoryNotFound.class)
    public ResponseEntity<ApiResponse<Object>> categoryNotFound(RuntimeException ex)
    {
        return  ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("Not found",List.of(ex.getMessage())));
    }

}
