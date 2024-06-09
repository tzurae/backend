package com.cymetrics.sharedpojo.enums;

import com.cymetrics.sharedpojo.enums.StatusCode;
import com.cymetrics.sharedpojo.pojo.PagedGridResult;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class PagedGridResultTest {

    @Test
    void testOfWithData() {
        // Given
        List<String> rows = Arrays.asList("Item 1", "Item 2", "Item 3");
        long records = 10;
        int page = 1;
        int pageSize = 3;

        // When
        PagedGridResult<String> result = PagedGridResult.of(rows, records, page, pageSize);

        // Then
        Assertions.assertEquals(StatusCode.OK.getValue(), result.getStatusCode());
        Assertions.assertEquals("Request successful", result.getMessage());
        Assertions.assertNull(result.getError());
        Assertions.assertEquals(page, result.getPage());
        Assertions.assertEquals(pageSize, result.getPageSize());
        Assertions.assertEquals(4, result.getTotal());
        Assertions.assertEquals(records, result.getRecords());
        Assertions.assertEquals(rows, result.getRows());
    }

    @Test
    void testOfWithEmptyData() {
        // Given
        List<String> rows = Collections.emptyList();
        long records = 0;
        int page = 1;
        int pageSize = 10;

        // When
        PagedGridResult<String> result = PagedGridResult.of(rows, records, page, pageSize);

        // Then
        Assertions.assertEquals(StatusCode.OK.getValue(), result.getStatusCode());
        Assertions.assertEquals("Request successful", result.getMessage());
        Assertions.assertNull(result.getError());
        Assertions.assertEquals(page, result.getPage());
        Assertions.assertEquals(pageSize, result.getPageSize());
        Assertions.assertEquals(0, result.getTotal());
        Assertions.assertEquals(records, result.getRecords());
        Assertions.assertTrue(result.getRows().isEmpty());
    }

    @Test
    void testError() {
        // Given
        StatusCode statusCode = StatusCode.INTERNAL_SERVER_ERROR;
        String errorMessage = "Internal server error";

        // When
        PagedGridResult<Void> result = PagedGridResult.error(statusCode, errorMessage);

        // Then
        Assertions.assertEquals(statusCode.getValue(), result.getStatusCode());
        Assertions.assertNull(result.getMessage());
        Assertions.assertEquals(errorMessage, result.getError());
        Assertions.assertEquals(0, result.getPage());
        Assertions.assertEquals(0, result.getPageSize());
        Assertions.assertEquals(0, result.getTotal());
        Assertions.assertEquals(0, result.getRecords());
        Assertions.assertNull(result.getRows());
    }

    @Test
    void testBuilderMethods() {
        // Given
        int statusCode = StatusCode.OK.getValue();
        String message = "Custom message";
        String error = "Custom error";
        int page = 2;
        int pageSize = 5;
        int total = 10;
        long records = 50;
        List<String> rows = Arrays.asList("Item 1", "Item 2");

        // When
        PagedGridResult<String> result = PagedGridResult.<String>builder()
                .statusCode(statusCode)
                .message(message)
                .error(error)
                .page(page)
                .pageSize(pageSize)
                .total(total)
                .records(records)
                .rows(rows)
                .build();

        // Then
        Assertions.assertEquals(statusCode, result.getStatusCode());
        Assertions.assertEquals(message, result.getMessage());
        Assertions.assertEquals(error, result.getError());
        Assertions.assertEquals(page, result.getPage());
        Assertions.assertEquals(pageSize, result.getPageSize());
        Assertions.assertEquals(total, result.getTotal());
        Assertions.assertEquals(records, result.getRecords());
        Assertions.assertEquals(rows, result.getRows());
    }
}
