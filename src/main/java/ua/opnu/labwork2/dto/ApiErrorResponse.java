package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Інформація про помилку")
public class ApiErrorResponse {

    @Schema(
            description = "Час виникнення помилки",
            example = "2026-06-15T14:30:00"
    )
    private LocalDateTime timestamp;

    @Schema(
            description = "HTTP статус відповіді",
            example = "404"
    )
    private int status;

    @Schema(
            description = "Текст повідомлення про помилку",
            example = "Користувача не знайдено"
    )
    private String message;

    public ApiErrorResponse() {
    }

    public ApiErrorResponse(LocalDateTime timestamp, int status, String message) {
        this.timestamp = timestamp;
        this.status = status;
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}