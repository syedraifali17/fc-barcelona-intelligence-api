package com.barca.api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        ErrorResponse error = new ErrorResponse();
        error.setStatus(404);
        error.setMessage(ex.getMessage());
        error.setTimestamp(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}

/*
       ## How it all connects
```
GET /api/seasons/999
        ↓
        SeasonService.getSeasonById(999)
        ↓
repository returns empty Optional
        ↓
orElseThrow fires → throws ResourceNotFoundException("Season does not exist")
        ↓
GlobalExceptionHandler catches it
        ↓
Returns 404 with clean JSON:
        {
        "status": 404,
        "message": "Season does not exist",
        "timestamp": "2026-04-05T01:05:00"

 */
