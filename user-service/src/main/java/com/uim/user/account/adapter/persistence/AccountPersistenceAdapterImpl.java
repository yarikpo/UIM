package com.uim.user.account.adapter.persistence;

import com.uim.api.user.domain.core.model.Account;
import com.uim.user.account.adapter.persistence.entity.AccountEntity;
import com.uim.user.account.adapter.persistence.mapper.AccountMapper;
import com.uim.user.account.adapter.persistence.repository.AccountRepository;
import com.uim.user.infrastructure.security.auth.AccountTokenProvider;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Slf4j
@RequiredArgsConstructor
public class AccountPersistenceAdapterImpl implements AccountPersistenceAdapter {

  private final AccountRepository accountRepository;
  private final AccountMapper accountMapper;
  private final AccountTokenProvider accountTokenProvider;

  @Override
  @Transactional(readOnly = true)
  public boolean existsById(UUID id) {
    return accountRepository.existsById(id);
  }

  @Override
  @Transactional
  public Account createFromSecurityContext() {
    Account authAccount = accountTokenProvider.getAccount();

    AccountEntity accountEntity =
        accountRepository
            .findById(authAccount.getId())
            .orElseGet(() -> accountMapper.toAccountEntity(authAccount));

    accountEntity.setName(authAccount.getName());
    accountEntity.setSurname(authAccount.getSurname());
    accountEntity.setEmail(authAccount.getEmail());
    accountEntity.setUpdatedAt(LocalDateTime.now());

    AccountEntity saved = accountRepository.save(accountEntity);
    return accountMapper.toAccount(saved);
  }

  @Override
  @Transactional(readOnly = true)
  public Optional<Account> findById(UUID id) {
    return accountRepository.findById(id).map(accountMapper::toAccount);
  }
}
