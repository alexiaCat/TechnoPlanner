package cl.alexia.technoplanner.exception;

import cl.alexia.technoplanner.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.client.HttpServerErrorException;
import java.util.stream.Collectors;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpServerErrorException.ServiceUnavailable.class)
    public ResponseEntity<ErrorResponseDto> handleServiceUnavailable(
            HttpServerErrorException.ServiceUnavailable ex) {

        ErrorResponseDto error = new ErrorResponseDto(
                LocalDateTime.now(),
                503,
                "Service Unavailable",
                "MusicBrainz no está disponible temporalmente"
        );

        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(error);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ErrorResponseDto> handleBadRequest(
            HandlerMethodValidationException ex) {

        String message = ex.getParameterValidationResults()
                .stream()
                .flatMap(result -> result.getResolvableErrors().stream())
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ErrorResponseDto error = new ErrorResponseDto(
                LocalDateTime.now(),
                ex.getStatusCode().value(),
                ex.getStatusCode().is4xxClientError()
                        ? "Bad Request" : "Internal Server Error",
                message
        );

        return ResponseEntity
                .status(ex.getStatusCode())
                .body(error);
    }
}