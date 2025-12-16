package com.expenseTracker.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
   @Autowired
   private AuthService authService;
   @PostMapping("/register")
   public String register(@RequestBody RegisterRequest reg)
   {
	   return authService.register(reg);
   }
   @PostMapping("/login")
   public String login(@RequestBody LoginRequest req)
   {
	   return authService.login(req);
   }
}
