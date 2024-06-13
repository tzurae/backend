package com.cymetrics.webcomponents.config;

import com.cymetrics.sharedpojo.enums.StatusCode;
import com.cymetrics.sharedpojo.pojo.JSONResult;
import com.cymetrics.webcomponents.exception.ResourceAlreadyExistsException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public JSONResult<Void> handleValidationExceptions(
        HttpServletRequest request,
        MethodArgumentNotValidException ex
    ) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return JSONResult.error(StatusCode.BAD_REQUEST, errors.toString());
    }

    /**
     * if jackson can't find the correct value when deserializing the value
     * the exception will be thrown out.
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public JSONResult<Void> handleHttpMessageNotReadableException(
        HttpMessageNotReadableException ex,
        WebRequest request
    ) {
        return JSONResult.error(StatusCode.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public JSONResult<Void> handleResourceAlreadyExistsException(
        HttpServletRequest request,
        ResourceAlreadyExistsException ex
    ) {
        return JSONResult.error(StatusCode.CONFLICT, ex.getMessage());
    }

}
