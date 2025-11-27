package com.axlab.airxelerateflight.resource.error;


import com.axlab.airxelerateflight.exception.FunctionalException;
import com.axlab.airxelerateflight.exception.InvalidCredentialsException;
import com.axlab.airxelerateflight.exception.NotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.hateoas.mediatype.problem.Problem;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class CustomizedResponseEntityExceptionHandler extends BaseResponseEntityExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(code = HttpStatus.NOT_FOUND)
    public Problem onNotFoundException(NotFoundException e) {
        return buildProblem(e, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(FunctionalException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public Problem onFunctionalException(FunctionalException e) {
        return buildProblem(e, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    @ResponseStatus(code = HttpStatus.UNAUTHORIZED)
    public Problem onInvalidCredentialsException(InvalidCredentialsException e) {
        return buildProblem(e, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(AuthenticationException.class)
    @ResponseStatus(code = HttpStatus.UNAUTHORIZED)
    public Problem onAuthenticationException(AuthenticationException e) {
        return buildProblem(e, HttpStatus.UNAUTHORIZED);
    }
}