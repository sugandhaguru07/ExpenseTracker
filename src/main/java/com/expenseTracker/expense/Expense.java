package com.expenseTracker.expense;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="expense")
public class Expense {
     @Id
     @GeneratedValue(strategy=GenerationType.IDENTITY)
     private Long id;
     private double amount;
     private String expenseName;  // means money is spent on what ,for example 200/- is spend to buy apple
     private String type;  //group of the expense, based on above example type of the expense is fruit
     private LocalDate date;
}
