package com.uim.map.infrastructure.client;

import com.uim.api.user.domain.core.model.Account;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PublicAccountClientAdapter {

  private final AccountClient accountClient;

  @Cacheable("accounts")
  @Retryable(maxAttempts = 3, backoff = @Backoff(delay = 2000))
  public Account getAccount(String token) {
    try {
      return accountClient.getAccountFromSecurityToken(token);
    } catch (FeignException e) {
      throw new UnauthorizedClientException(e);
    }
  }
}
