package com.uim.map.infrastructure;

import com.uim.api.user.domain.core.model.Account;
import com.uim.map.model.Point;
import com.uim.map.model.SelectAreaDto;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Fixtures {

  public static UUID ACCOUNT_ID = UUID.randomUUID();

  public static Account getAccount() {
    return new Account(
        ACCOUNT_ID,
        "name",
        "surname",
        "email@email.com",
        LocalDateTime.now(),
        LocalDateTime.now(),
        0L);
  }

  public static SelectAreaDto getSelectArea() {
    return new SelectAreaDto(
        List.of(new Point(1.0, 1.0), new Point(1.0, 2.0), new Point(2.0, 1.0)));
  }
}
