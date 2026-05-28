package com.example.btth_28_5_2026.model.dto.response;

import org.springframework.http.HttpStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ApiDataResponse<T> {
    private Boolean success;
    private String message;
    private T data;
    private HttpStatus httpStatus;
}
