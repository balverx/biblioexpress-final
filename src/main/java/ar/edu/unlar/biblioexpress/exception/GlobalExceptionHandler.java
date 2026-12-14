package ar.edu.unlar.biblioexpress.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import ar.edu.unlar.biblioexpress.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MaterialNoEncontradoException.class)
    public ResponseEntity<ErrorResponse> manejarMaterialNoEncontrado(
            MaterialNoEncontradoException e) {

        ErrorResponse error = new ErrorResponse(e.getMessage());

        return ResponseEntity.status(404).body(error);
    }

    @ExceptionHandler(MaterialNoDisponibleException.class)
    public ResponseEntity<ErrorResponse> manejarNoDisponible(
            MaterialNoDisponibleException e) {

        ErrorResponse error = new ErrorResponse(e.getMessage());

        return ResponseEntity.status(409).body(error);
    }

    @ExceptionHandler(MaterialNoPrestadoException.class)
    public ResponseEntity<ErrorResponse> manejarNoPrestado(
            MaterialNoPrestadoException e) {

        ErrorResponse error = new ErrorResponse(e.getMessage());

        return ResponseEntity.status(409).body(error);
    }

    @ExceptionHandler(SocioNoEncontradoException.class)
    public ResponseEntity<ErrorResponse> manejarSocioNoEncontrado(
            SocioNoEncontradoException e) {

        ErrorResponse error = new ErrorResponse(e.getMessage());

        return ResponseEntity.status(404).body(error);
    }
}