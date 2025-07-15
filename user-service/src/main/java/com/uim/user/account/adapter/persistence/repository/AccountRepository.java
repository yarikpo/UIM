package com.uim.user.account.adapter.persistence.repository;

import com.uim.user.account.adapter.persistence.entity.AccountEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<AccountEntity, UUID> {

  Optional<AccountEntity> findById(UUID id);
}
