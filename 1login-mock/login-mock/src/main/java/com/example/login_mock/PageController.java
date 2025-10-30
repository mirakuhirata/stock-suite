package com.example.login_mock;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

  @GetMapping("/login")
  public String login() {
    // static の /login.html を拡張子なしで見せる
    return "forward:/login.html";
  }

  @GetMapping("/inventory/product")
  public String product() {
    // static の /inventory/product.html を拡張子なしで見せる
    return "forward:/inventory/product.html";
  }
}
