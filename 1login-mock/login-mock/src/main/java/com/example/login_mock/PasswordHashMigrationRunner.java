package com.example.login_mock;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import com.example.login_mock.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@Component
public class PasswordHashMigrationRunner implements CommandLineRunner {
  private final UserRepository users;
  private final PasswordEncoder encoder;
  public PasswordHashMigrationRunner(UserRepository users, PasswordEncoder encoder) {
    this.users = users;
    this.encoder = encoder;
  }
  @Override @Transactional
  public void run(String... args) {
    users.findAll().forEach(u -> {
      var pw = u.getPassword();
      if (pw == null) return;
      if (!(pw.startsWith("$2a$") || pw.startsWith("$2b$") || pw.startsWith("$2y$"))) {
        u.setPassword(encoder.encode(pw));
        users.save(u);
        System.out.println("[PasswordHashMigration] migrated: " + u.getUsername());
      }
    });
  }
}
