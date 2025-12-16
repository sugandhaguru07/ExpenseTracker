package com.expenseTracker.report;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("Report")
public class ReportController {
   @Autowired
   private ReportService reportService;
   @GetMapping("/monthlyReport")
   public Map<String,Double> monthlyReport()
   {
	   return reportService.monthlyReport();
   }
   @GetMapping("/weeklyReport")
   public Map<String,Double> weeklyReport()
   {
	   return reportService.weeklyReport();
   }
   @GetMapping("/typeReport")
   public Map<String,Double> typeReport()
   {
	   return reportService.getTypeReport();
   }
}
