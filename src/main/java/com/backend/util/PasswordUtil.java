// src/main/java/util/PasswordUtil.java
package com.backend.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordUtil {

  private PasswordUtil() {
  }

  public static void main(String[] args) {
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    String password = "Admin123*";
    String hash = encoder.encode(password);

    System.out.println("Password: " + password);
    System.out.println("Hash: " + hash);
  }
}
