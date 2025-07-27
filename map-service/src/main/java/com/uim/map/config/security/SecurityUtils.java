package com.uim.map.config.security;

import com.uim.api.user.domain.core.model.Account;
import com.uim.map.infrastructure.client.PublicAccountClientAdapter;
import com.uim.map.infrastructure.client.UnauthorizedClientException;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
@RequiredArgsConstructor
public class SecurityUtils {

  private final PublicAccountClientAdapter accountClientAdapter;

  public UUID getCurrentUserId() {
    return getCurrentUser().getId();
  }

  public Account getCurrentUser() {
    return accountClientAdapter.getAccount(getAuthHeader());
  }

  public static String getAuthHeader() {
    ServletRequestAttributes attrs =
        (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
    if (attrs != null) {
      return attrs.getRequest().getHeader("Authorization");
    }
    throw new UnauthorizedClientException();
  }
}
