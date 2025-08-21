package com.prosper.tontine.web;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice
public class RestExceptionHandler {

  @ExceptionHandler(DataIntegrityViolationException.class)
  @ResponseStatus(HttpStatus.CONFLICT)
  public Map<String,String> conflict(DataIntegrityViolationException ex) {
    return Map.of("error","Conflict","message","Le numéro de téléphone existe déjà.");
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public Map<String,String> badRequest(MethodArgumentNotValidException ex) {
    var first = ex.getBindingResult().getFieldErrors().stream().findFirst();
    String msg = first.map(f -> f.getField()+": "+f.getDefaultMessage()).orElse("Requête invalide");
    return Map.of("error","Bad Request","message", msg);
  }
}
