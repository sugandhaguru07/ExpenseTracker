package com.expenseTracker.expense;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/expense")
public class ExpenseController {
    @Autowired
    private ExpenseService expService;
    @Autowired
    private ExpenseRepository expRepo;
    @GetMapping
    public List<Expense> getAllExp()
    {
    	return expService.getAll();
    }
    @GetMapping("/type/{type}")
    public List<Expense> getExpensesBasedOnType(@PathVariable String type)
    {
    	return expRepo.findByType(type);
    }
    @GetMapping("/weeklyExpense")
    public Map<String,Double> weeklyReport(){
    	LocalDate today=LocalDate.now();     //Will return current date
    	LocalDate weekBeforeDate=today.minusDays(7);   //Will return date a week ago from today
    	List<Expense> expenses=expRepo.findByDateBetween(weekBeforeDate,today);   //Fetches all expenses records between weekBefore and today from the database. The list will be like: 2025-12-01 -> 100/- ,2025-12-02 -> 300/- , 2025-12-01 -> 150/- ,...
    	return expenses.stream()
    			               .collect(Collectors.groupingBy(e -> e.getDate().toString(),  //This will group expenses based on their date, ex: All expenses of 2025-12-01 will be grouped together.
    			            	        Collectors.summingDouble(Expense::getAmount)));  //For each date group, this sums all the expense amounts.
    }
    @GetMapping("/monthlyExpense")
    public Map<String,Double> monthlyReport(){
    	YearMonth month=YearMonth.now();  
    	LocalDate start=month.atDay(1);   
    	LocalDate end=month.atEndOfMonth(); 
    	List<Expense> expenses=expRepo.findByDateBetween(start, end);  
    	return expenses.stream()
    			       .collect(Collectors.groupingBy(e->e.getType(),
    			                Collectors.summingDouble(Expense::getAmount)));
    			       
    }
    @PostMapping("/addExpense")
    public Expense addExp(@RequestBody Expense exp,Authentication auth)
    {
    	String email=auth.getName();
    	return expService.addExpense(exp,email);
    }
    @PutMapping("/update/{id}")
    public Expense updateExp(@RequestBody Expense e,@PathVariable Long id)
    {
    	return expService.updateAnExpense(id, e);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteExp(@PathVariable Long id)
    {
    	expService.deleteExpense(id);
    }
    
}
 