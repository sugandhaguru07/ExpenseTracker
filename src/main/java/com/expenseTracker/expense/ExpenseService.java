package com.expenseTracker.expense;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expenseTracker.email.EmailService;

@Service
public class ExpenseService {
   @Autowired
   private ExpenseRepository expenseRepo;
   @Autowired
   private EmailService emailService;
   public Expense addExpense(Expense e,String email)
   {
	   Expense saved = expenseRepo.save(e);
	   double total=expenseRepo.findByDateBetween(LocalDate.now().withDayOfMonth(1), LocalDate.now())
			         .stream().mapToDouble(Expense::getAmount).sum();
	   double limit=10000;
	   if(total>limit)
	   {
		   emailService.sendMailForOverSpending(email, limit, total);
	   }
	   return saved;
   }
   public Expense updateAnExpense(Long id,Expense newExpense)
   {
	   Expense old=expenseRepo.findById(id).orElseThrow();
	   old.setAmount(newExpense.getAmount());
	   old.setDate(newExpense.getDate());
	   old.setExpenseName(newExpense.getExpenseName());
	   old.setType(newExpense.getType());
	   return expenseRepo.save(old);
   }
   public void deleteExpense(Long id)
   {
	   Expense exp=expenseRepo.findById(id).orElseThrow();
	   expenseRepo.delete(exp);
   }
   public List<Expense> getAll()
   {
	   return expenseRepo.findAll();
   }
}
