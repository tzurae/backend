package com.cymetrics.sharedpojo.enums;

import com.cymetrics.sharedpojo.enums.StatusCode;
import com.cymetrics.sharedpojo.pojo.JSONResult;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Optional;

class JSONResultTest {

    @Test
    void testOkWithData() {
        // Given
        String data = "Test data";

        // When
        JSONResult<String> result = JSONResult.ok(data);

        // Then
        Assertions.assertTrue(result.isSuccess());
        Assertions.assertEquals(StatusCode.OK, result.getStatus());
        Assertions.assertEquals("OK", result.getMessage());
        Assertions.assertEquals(Optional.of(data), result.getData());
    }

    @Test
    void testOkWithoutData() {
        // When
        JSONResult<Void> result = JSONResult.ok();

        // Then
        Assertions.assertTrue(result.isSuccess());
        Assertions.assertEquals(StatusCode.OK, result.getStatus());
        Assertions.assertEquals("OK", result.getMessage());
        Assertions.assertEquals(Optional.empty(), result.getData());
    }

    @Test
    void testError() {
        // Given
        StatusCode statusCode = StatusCode.BAD_REQUEST;
        String errorMessage = "Bad request";

        // When
        JSONResult<Void> result = JSONResult.error(statusCode, errorMessage);

        // Then
        Assertions.assertFalse(result.isSuccess());
        Assertions.assertEquals(statusCode, result.getStatus());
        Assertions.assertEquals(errorMessage, result.getMessage());
        Assertions.assertNull(result.getData());
    }

    @Test
    void testBuilderMethods() {
        // Given
        boolean success = true;
        StatusCode statusCode = StatusCode.CREATED;
        String message = "Created";
        String data = "Test data";

        // When
        JSONResult<String> result = JSONResult.<String>builder()
                .success(success)
                .status(statusCode)
                .message(message)
                .data(Optional.of(data))
                .build();

        // Then
        Assertions.assertEquals(success, result.isSuccess());
        Assertions.assertEquals(statusCode, result.getStatus());
        Assertions.assertEquals(message, result.getMessage());
        Assertions.assertEquals(Optional.of(data), result.getData());
    }
}