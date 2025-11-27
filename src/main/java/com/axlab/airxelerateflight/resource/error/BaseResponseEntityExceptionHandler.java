package com.axlab.airxelerateflight.resource.error;


import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.hateoas.mediatype.problem.Problem;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Used for handling base Java / Spring Exceptions
 */

@Slf4j
public class BaseResponseEntityExceptionHandler {

    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public Problem onMissingServletRequestParameterException(MissingServletRequestParameterException e) {
        return buildProblem(e, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(SocketTimeoutException.class)
    @ResponseStatus(code = HttpStatus.REQUEST_TIMEOUT)
    public Problem onSocketTimeoutException(SocketTimeoutException e) {
        return buildProblem(e, HttpStatus.REQUEST_TIMEOUT);
    }

    @ExceptionHandler(IOException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public Problem onIOException(IOException e) {
        log.error("IOException", e);
        return buildProblem(e, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({BindException.class, MethodArgumentNotValidException.class})
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public List<Problem> onBindException(BindException e) {
        return e.getBindingResult().getFieldErrors().stream().map(f ->
                buildProblem(f.getField(), HttpStatus.BAD_REQUEST, f.getDefaultMessage())
        ).toList();
    }

    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public List<Problem> onConstraintViolationException(ConstraintViolationException e) {
        Set<ConstraintViolation<?>> violations = e.getConstraintViolations();

        return violations.stream().map(violation ->
                buildProblem(violation.getPropertyPath().toString(), HttpStatus.BAD_REQUEST, violation.getMessage())
        ).toList();
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public Problem onMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException e) {
        var title = e.getName() + " should be of type " + Optional.ofNullable(e.getRequiredType()).map(Class::getName).orElse("");
        return buildProblem(title, HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public Problem onHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        return buildProblem(e, HttpStatus.BAD_REQUEST);
    }

    Problem buildProblem(Exception e, HttpStatus status) {
        String title = e.getClass().getSimpleName();
        String detail = e.getMessage();
        return buildProblem(title, status, detail);
    }

    Problem buildProblem(String title, HttpStatus status, String detail) {
        return Problem.create()
                .withTitle(title)
                .withStatus(status)
                .withDetail(detail);
    }
}
