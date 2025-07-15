package com.uim.user.account.adapter.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Version;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "account")
public class AccountEntity {

  @Id
  @Column(name = "id", nullable = false, unique = true, updatable = false)
  private UUID id;

  @Column(name = "name", length = 256)
  private String name;

  @Column(name = "surname", length = 256)
  private String surname;

  @Column(name = "email", nullable = false, unique = true, length = 256)
  private String email;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;

  @Version private Long version;
}
