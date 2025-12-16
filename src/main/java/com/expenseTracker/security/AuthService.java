package com.expenseTracker.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.expenseTracker.user.User;
import com.expenseTracker.user.UserRepository;

@Service
public class AuthService {
   @Autowired
   private UserRepository userRepo;
   @Autowired
   private JwtUtil jwt;
   @Autowired
   private PasswordEncoder encoder;
   public String register(RegisterRequest reg)
   {
	   User user=new User();
	   user.setUsername(reg.getUsername());
	   user.setEmail(reg.getEmail());
	   user.setPassword(encoder.encode(reg.getPassword()));
	   userRepo.save(user);
	   return "Successfully registered!!";
   }
   public String login(LoginRequest logReq)
   {
	   User user=userRepo.findByEmail(logReq.email)
			             .orElseThrow(()->new RuntimeException("User not found"));
	   if(!encoder.matches(logReq.password,user.getPassword()))
	   {
		   throw new RuntimeException("Invalid password");
	   }
	   return jwt.generateToken(user.getEmail());
			             
   }
}
