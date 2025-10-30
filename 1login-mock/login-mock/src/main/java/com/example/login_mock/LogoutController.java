package com.example.login_mock;

import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class LogoutController {
  @PostMapping("/logout/")
  public Map<String, String> logout(HttpSession s) {
    if (s != null) s.invalidate();
    return Map.of("detail", "logged out");
  }
}

