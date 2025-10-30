package com.example.login_mock;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class AuthFilter implements Filter {
  @Override
  public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
      throws IOException, ServletException {
    HttpServletRequest r = (HttpServletRequest) req;
    HttpServletResponse w = (HttpServletResponse) res;
    String path = r.getRequestURI();

    // 保護が必要なパス
    boolean protect = (path.startsWith("/inventory/") || path.startsWith("/api/inventory/"))
        && !path.equals("/login") && !path.startsWith("/api/inventory/login/");

    // 戻る対策：守られた画面にはキャッシュ禁止ヘッダを追加
    if (path.startsWith("/inventory/")) {
      w.setHeader("Cache-Control","no-store, no-cache, must-revalidate");
      w.setHeader("Pragma","no-cache");
    }

    var session = r.getSession(false);
    if (protect && (session == null || session.getAttribute("uid") == null)) {
      w.sendRedirect("/login");
      return;
    }

    chain.doFilter(req, res);
  }
}
