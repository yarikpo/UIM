package com.uim.user.infrastructure.security.auth;

import com.uim.user.account.adapter.persistence.AccountPersistenceAdapter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.GenericFilterBean;

@Component
@RequiredArgsConstructor
@Slf4j
public class AccountSecurityFilter extends GenericFilterBean {

  private final AccountPersistenceAdapter accountPersistenceAdapter;

  @Override
  public void doFilter(
      ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
      throws IOException, ServletException {
    accountPersistenceAdapter.createFromSecurityContext();
    filterChain.doFilter(servletRequest, servletResponse);
  }
}
