package com.uim.map.infrastructure.web;

import com.uim.map.infrastructure.client.UnauthorizedClientException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class WebExceptionHandler {

  @ExceptionHandler(UnauthorizedClientException.class)
  public ResponseEntity<ErrorDto> handleException(final Exception ex, final WebRequest request) {
    return new ResponseEntity<>(new ErrorDto(ex.getMessage()), HttpStatus.UNAUTHORIZED);
  }
}
