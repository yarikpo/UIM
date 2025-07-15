package com.uim.user.account.adapter.persistence;

import com.uim.api.user.domain.core.model.Account;
import java.util.Optional;
import java.util.UUID;

public interface AccountPersistenceAdapter {

  boolean existsById(UUID id);

  Account createFromSecurityContext();

  Optional<Account> findById(UUID id);
}
