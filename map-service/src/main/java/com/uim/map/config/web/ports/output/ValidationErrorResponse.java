package com.uim.map.config.web.ports.output;

import static com.uim.map.infrastructure.util.GlobalConstants.VALIDATION_FAILED;

import java.util.List;

public record ValidationErrorResponse(String errorCode, List<ErrorExtension> errors) {
  public ValidationErrorResponse(List<ErrorExtension> errorExtensions) {
    this(VALIDATION_FAILED, errorExtensions);
  }
}
