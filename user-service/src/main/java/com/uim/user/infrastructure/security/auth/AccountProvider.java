package com.uim.user.infrastructure.security.auth;

import com.uim.api.user.domain.core.model.Account;
import com.uim.user.account.adapter.persistence.AccountPersistenceAdapter;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AccountProvider {
  private final AccountPersistenceAdapter accountPersistenceAdapter;

  public Account getAccount() {
    UUID id = UUID.fromString(SecurityContextHolder.getContext().getAuthentication().getName());

    boolean accountExists = accountPersistenceAdapter.existsById(id);
    if (accountExists) {
      return accountPersistenceAdapter.findById(id).orElseThrow();
    }

    Map<String, Object> claims =
        ((Jwt) (SecurityContextHolder.getContext().getAuthentication().getPrincipal())).getClaims();
    return new Account.Builder()
        .id(id)
        .name(claims.getOrDefault("cognito:username", null).toString())
        .email(claims.getOrDefault("email", null).toString())
        .createdAt(LocalDateTime.now())
        .updatedAt(LocalDateTime.now())
        .build();
  }
}
