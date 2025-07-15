package com.uim.user.account.adapter.persistence.mapper;

import com.uim.api.user.domain.core.model.Account;
import com.uim.user.account.adapter.persistence.entity.AccountEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountMapper {

  Account toAccount(AccountEntity accountEntity);

  AccountEntity toAccountEntity(Account account);
}
