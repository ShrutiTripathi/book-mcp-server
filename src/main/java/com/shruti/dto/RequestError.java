package com.shruti.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestError {
    private LocalDateTime timestamp;
    private String errorCode;
    private String errorMessage;
    private List<ErrorField> errors;
}
