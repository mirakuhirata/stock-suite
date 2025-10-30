package com.example.login_mock;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class LoginAudit {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String username;
  private String maskedPassword;
  private LocalDateTime loggedAt;

  public LoginAudit() {}

  public void setUsername(String username) { this.username = username; }
  public void setMaskedPassword(String maskedPassword) { this.maskedPassword = maskedPassword; }
  public void setLoggedAt(LocalDateTime loggedAt) { this.loggedAt = loggedAt; }
}

