package com.researchhub.controller;

import com.researchhub.model.AppUser; import com.researchhub.service.AuthService;
import jakarta.servlet.http.HttpSession; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller public class AuthController {
 private final AuthService auth; public AuthController(AuthService auth){this.auth=auth;}
 @GetMapping("/") public String home(HttpSession session){return session.getAttribute("userId")==null?"redirect:/login":"redirect:/dashboard";}
 @GetMapping("/register") public String registerPage(){return "register";}
 @PostMapping("/register") public String register(@RequestParam String name,@RequestParam String email,@RequestParam String password,RedirectAttributes flash){try{AppUser u=auth.register(name,email,password);flash.addFlashAttribute("success","Account created. Please sign in.");return "redirect:/login";}catch(IllegalArgumentException e){flash.addFlashAttribute("error",e.getMessage());return "redirect:/register";}}
 @GetMapping("/login") public String loginPage(){return "login";}
 @PostMapping("/login") public String login(@RequestParam String email,@RequestParam String password,HttpSession session,RedirectAttributes flash){try{AppUser u=auth.login(email,password);session.setAttribute("userId",u.getId());session.setAttribute("userName",u.getName());return "redirect:/dashboard";}catch(IllegalArgumentException e){flash.addFlashAttribute("error",e.getMessage());return "redirect:/login";}}
 @PostMapping("/logout") public String logout(HttpSession session){session.invalidate();return "redirect:/login";}
}
