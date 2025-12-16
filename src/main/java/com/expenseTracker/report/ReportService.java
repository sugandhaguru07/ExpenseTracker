package com.expenseTracker.report;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expenseTracker.expense.ExpenseRepository;

@Service
public class ReportService {
@Autowired
private ExpenseRepository expenseRepo;
public Map<String,Double> convertToMap(List<Object[]> data)
{
	Map<String,Double> result=new LinkedHashMap<>();
	for(Object[] row:data) {
	  String key=row[0].toString();
	  Double value=((Number)row[1]).doubleValue();
	  result.put(key, value);
	}
	return result;
}
public Map<String,Double> monthlyReport()
{
	LocalDate start=LocalDate.now().withDayOfMonth(1);
	LocalDate end=LocalDate.now();
	return convertToMap(expenseRepo.sumByDateBetween(start,end));
}
public Map<String,Double> weeklyReport(){
	LocalDate end=LocalDate.now();
	LocalDate start=end.minusDays(6);
	return convertToMap(expenseRepo.sumByDateBetween(start, end));
}
public Map<String,Double> getTypeReport()
{
	return convertToMap(expenseRepo.sumByType());
}
}

