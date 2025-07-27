package com.uim.map.infrastructure.client;

import com.uim.api.user.domain.core.model.Account;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "publicAccountClient", url = "http://localhost:18083/user/public/api/v1")
public interface AccountClient {

  @GetMapping("/account")
  Account getAccountFromSecurityToken(@RequestHeader("Authorization") String token);
}
