package com.luismontes.projects.exception;

import com.luismontes.projects.dto.response.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 *
 * @author lfmontesc
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ObjectNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleObjectNotFoundException(
            ObjectNotFoundException ex, HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.NOT_FOUND,
                request,
                "Lo siento, no se pudo encontrar la información solicitada. "
                + "Por favor, revise la URL o intente otra búsqueda",
                ex.getMessage()
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            Exception ex, HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                request,
                "¡Uy! Algo salió mal en nuestro servidor. Inténtalo de nuevo más tarde.",
                ex.getMessage()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex, HttpServletRequest request) {

        String errores = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                request,
                "Error de validación en los datos enviados",
                errores
        );
    }

    @ExceptionHandler(ImageStorageException.class)
    public ResponseEntity<ErrorResponse> handleImageStorageException(
            ImageStorageException ex, HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST, // O puedes usar INTERNAL_SERVER_ERROR según el caso
                request,
                "Error al procesar la imagen. Verifique el archivo e intente nuevamente.",
                ex.getMessage()
        );
    }

    @ExceptionHandler(DuplicateAssociationException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateAssociationException(
            DuplicateAssociationException ex, HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.CONFLICT,
                request,
                "Conflicto en la operación. Ya existe la asociación solicitada.",
                ex.getMessage()
        );
    }
    
     @ExceptionHandler(AssociationNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleAssociationNotFoundException(
            AssociationNotFoundException ex, HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.CONFLICT,
                request,
                "Conflicto en la operación. No existe la asociación solicitada.",
                ex.getMessage()
        );
    }

    private ResponseEntity<ErrorResponse> buildErrorResponse(
            HttpStatus status, HttpServletRequest request,
            String userMessage, String detailMessage) {

        ZoneId zoneId = ZoneId.of("America/Bogota");
        LocalDateTime timestamp = LocalDateTime.now(zoneId);

        ErrorResponse errorResponse = new ErrorResponse(
                status.value(),
                request.getRequestURL().toString(),
                request.getMethod(),
                userMessage,
                detailMessage,
                timestamp,
                null
        );

        return ResponseEntity.status(status).body(errorResponse);
    }

}
