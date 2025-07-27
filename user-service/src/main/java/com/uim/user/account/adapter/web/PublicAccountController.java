package com.uim.user.account.adapter.web;

import com.uim.api.user.domain.core.model.Account;
import com.uim.user.infrastructure.security.auth.AccountProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/public/api/v1")
@RequiredArgsConstructor
public class PublicAccountController {

  private final AccountProvider accountProvider;

  @GetMapping("/account")
  public ResponseEntity<Account> getAccountFromSecurityToken() {
    return ResponseEntity.ok(accountProvider.getAccount());
  }
}
