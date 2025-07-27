package com.uim.map.infrastructure.client;

public class UnauthorizedClientException extends RuntimeException {

  public static final String UNAUTHORIZED_EXCEPTION_MESSAGE =
      "User is unauthorized or user service is unavailable";

  public UnauthorizedClientException(Throwable cause) {
    super(UNAUTHORIZED_EXCEPTION_MESSAGE, cause);
  }

  public UnauthorizedClientException() {
    super(UNAUTHORIZED_EXCEPTION_MESSAGE);
  }
}
