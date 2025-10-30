package com.example.login_mock;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.example.login_mock.repository.UserRepository;

import org.springframework.http.HttpStatus;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDateTime;
import org.springframework.security.crypto.password.PasswordEncoder; // ← 追加

@RestController
@RequestMapping("/api/inventory")
public class LoginController {

  private final LoginAuditRepository auditRepo;
  private final UserRepository userRepo;
  private final PasswordEncoder passwordEncoder; // ← 追加

  public LoginController(LoginAuditRepository auditRepo,
                         UserRepository userRepo,
                         PasswordEncoder passwordEncoder) { // ← 追加
    this.auditRepo = auditRepo;
    this.userRepo = userRepo;
    this.passwordEncoder = passwordEncoder;       // ← 追加
  }

  public record LoginReq(String username, String password) {}
  public record NextPageRes(String next) {}

  @PostMapping("/login/")
  public NextPageRes login(@RequestBody LoginReq req, HttpSession session) {
    // 1) DBからユーザー取得
    var userOpt = userRepo.findByUsername(req.username());

    // 2) パスワード一致（BCryptで照合）
    boolean ok = userOpt.isPresent()
              && passwordEncoder.matches(req.password(), userOpt.get().getPassword()); // ← 変更

    // 3) 監査ログ（パスは保存しない）
    var audit = new LoginAudit();
    audit.setUsername(req.username());
    audit.setMaskedPassword("****");
    audit.setLoggedAt(LocalDateTime.now());
    auditRepo.save(audit);

    if (!ok) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "invalid credentials");

    // 4) OK → セッションにuid保存（AuthFilterの判定に使う）
    session.setAttribute("uid", userOpt.get().getId());

    // 次画面へ
    return new NextPageRes("/inventory/product");
  }
}
