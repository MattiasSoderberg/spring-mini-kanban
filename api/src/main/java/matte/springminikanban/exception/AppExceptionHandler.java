package matte.springminikanban.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppExceptionHandler {

    @ExceptionHandler({BoardNotFoundException.class, TaskNotFoundException.class})
    public ResponseEntity<String> handleBoardNotFoundException(RuntimeException ex) {
        return ResponseEntity.status(404).body(ex.getMessage());
    }
}
