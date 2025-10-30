package com.example.login_mock;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.login_mock.LoginAudit;  // ← 明示import（同パッケージでもOK）

public interface LoginAuditRepository extends JpaRepository<LoginAudit, Long> {}

