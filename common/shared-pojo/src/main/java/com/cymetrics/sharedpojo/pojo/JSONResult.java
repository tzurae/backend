package com.cymetrics.sharedpojo.pojo;

import com.cymetrics.sharedpojo.enums.StatusCode;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Optional;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class JSONResult<T> {
    private boolean success;
    private StatusCode status;
    private String message;
    private Optional<T> data;

    public static <T> JSONResult<T> ok() {
        return ok(null);
    }

    public static <T> JSONResult<T> ok(T data) {
        return JSONResult.<T>builder()
                .success(true)
                .status(StatusCode.OK)
                .message("OK")
                .data(Optional.ofNullable(data))
                .build();
    }

    public static <T> JSONResult<T> error(StatusCode statusCode, String msg) {
        return JSONResult.<T>builder()
                .success(false)
                .status(statusCode)
                .message(msg)
                .build();
    }
}
