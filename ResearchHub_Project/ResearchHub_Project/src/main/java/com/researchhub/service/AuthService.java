package com.researchhub.service;

import com.researchhub.model.AppUser; import com.researchhub.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service;

@Service public class AuthService {
 private final UserRepository users; private final PasswordEncoder encoder;
 public AuthService(UserRepository users, PasswordEncoder encoder){this.users=users;this.encoder=encoder;}
 public AppUser register(String name,String email,String password){
  String normalized=email.trim().toLowerCase(); if(users.existsByEmailIgnoreCase(normalized)) throw new IllegalArgumentException("An account with this email already exists.");
  if(password==null || password.length()<8) throw new IllegalArgumentException("Password must contain at least 8 characters.");
  AppUser u=new AppUser();u.setName(name.trim());u.setEmail(normalized);u.setPasswordHash(encoder.encode(password));return users.save(u);
 }
 public AppUser login(String email,String password){AppUser u=users.findByEmailIgnoreCase(email.trim()).orElseThrow(()->new IllegalArgumentException("Invalid email or password.")); if(!encoder.matches(password,u.getPasswordHash())) throw new IllegalArgumentException("Invalid email or password."); return u;}
}
