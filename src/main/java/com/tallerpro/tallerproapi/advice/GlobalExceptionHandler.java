package com.tallerpro.tallerproapi.advice;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice // Le dice a Spring que esta clase vigila todos los Controladores
public class GlobalExceptionHandler {

    /**
     * Este metodo se activa CADA VEZ que una validacion @Valid falla.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        // Obtenemos todos los errores de campo (ej. "password", "email")
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String fieldName = error.getField(); // El nombre del campo (ej. "password")
            String errorMessage = error.getDefaultMessage(); // El mensaje (ej. "La contraseña debe tener al menos 8 caracteres")
            errors.put(fieldName, errorMessage);
        });

        return errors;
    }

    /**
     * Este metodo atrapa los otros errores que lanzamos manualmente
     * (ej. "El correo ya está en uso")
     */
    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleRuntimeException(RuntimeException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return error;
    }
}