package com.expenseTracker.expense;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ExpenseRepository extends JpaRepository<Expense,Long>{
    List<Expense> findByDateBetween(LocalDate start,LocalDate end);
    List<Expense> findByType(String type);
    
    @Query("select e.date,sum(e.amount) from Expense e where e.date between :start and :end group by e.date order by e.date")
    List<Object[]> sumByDateBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);
    
    @Query("select e.type,sum(e.amount) from Expense e group by e.type")
    List<Object[]> sumByType();
    
}
