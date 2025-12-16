package com.expenseTracker.email;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
   @Autowired
   private JavaMailSender mailSender;
   public void sendMailForOverSpending(String email,double monthlyLimit,double spent)
   {
	   SimpleMailMessage msg=new SimpleMailMessage();
	   msg.setTo(email);
	   msg.setSubject("Overspending alert");
	   msg.setText("Your monthly spending exceeded limit:"+monthlyLimit+",Spend:"+spent);
	   mailSender.send(msg);
   }
}
