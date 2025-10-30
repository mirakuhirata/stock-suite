package com.example.login_mock.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user") // テーブル名 user（MySQLで使えます）
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY) // ← MySQLのAUTO_INCREMENTに対応
  private Long id;

  @Column(name = "user_name", nullable = false, unique = true)
  private String username;

  @Column(name = "user_password", nullable = false)
  private String password; // まずは平文で照合（後でハッシュに置換）

  // --- getter / setter ---
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getUsername() { return username; }
  public void setUsername(String username) { this.username = username; }

  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }
}
