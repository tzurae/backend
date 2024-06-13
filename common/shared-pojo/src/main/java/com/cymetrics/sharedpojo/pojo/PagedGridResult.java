package com.cymetrics.sharedpojo.pojo;

import com.cymetrics.sharedpojo.enums.StatusCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PagedGridResult<T> {

    private int statusCode;

    private String message;

    private String error;

    private int page;

    private int pageSize;

    private int total;

    private long records;

    private List<T> rows;

    public static <T> PagedGridResult<T> of(
        List<T> rows,
        long records,
        int page,
        int pageSize
    ) {
        int total = (int) Math.ceil((double) records / pageSize);
        return PagedGridResult.<T>builder()
            .statusCode(StatusCode.OK.getValue())
            .message("Request successful")
            .rows(rows)
            .records(records)
            .page(page)
            .pageSize(pageSize)
            .total(total)
            .build();
    }

    public static <T> PagedGridResult<T> error(
        StatusCode statusCode,
        String error
    ) {
        return PagedGridResult.<T>builder()
            .statusCode(statusCode.getValue())
            .error(error)
            .build();
    }

}
