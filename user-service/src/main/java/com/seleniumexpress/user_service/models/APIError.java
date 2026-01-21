package com.seleniumexpress.user_service.models;

import java.time.LocalDateTime;

public record APIError(LocalDateTime timestamp, int status, String errorMessage, String message, String path){

}
