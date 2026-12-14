package dev.sorokin.eventmanager.handler;

import dev.sorokin.eventmanager.dto.ErrorMessageResponse;
import dev.sorokin.eventmanager.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorMessageResponse> handleNotFound(ResourceNotFoundException exception) {
        return createErrorResponse(
                HttpStatus.NOT_FOUND,
                "Сущность не найдена",
                exception.getMessage()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorMessageResponse> handleValidation(MethodArgumentNotValidException exception) {
        String detailedMessage = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error ->
                        error.getField() + ": " + error.getDefaultMessage()
                )
                .findFirst()
                .orElse("Некорректные данные запроса");

        return createErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Некорректный запрос",
                detailedMessage
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorMessageResponse> handleInvalidJson(HttpMessageNotReadableException exception) {
        return createErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Некорректный запрос",
                "Не удалось прочитать тело запроса"
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorMessageResponse> handleInternalError(Exception exception) {
        return createErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Внутренняя ошибка сервера",
                "Произошла непредвиденная ошибка"
        );
    }

    private ResponseEntity<ErrorMessageResponse> createErrorResponse(
            HttpStatus status,
            String message,
            String detailedMessage
    ) {
        ErrorMessageResponse response = ErrorMessageResponse.builder()
                .message(message)
                .detailedMessage(detailedMessage)
                .dateTime(LocalDateTime.now())
                .build();

        return ResponseEntity.status(status).body(response);
    }
}
