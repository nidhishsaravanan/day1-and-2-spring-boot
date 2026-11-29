package com.example.finance.controller;
import com.example.finance.model.TransactionType;
import com.example.finance.service.FinanceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class DashboardController {
 private final FinanceService service; public DashboardController(FinanceService service){this.service=service;}
 @GetMapping({"/","/dashboard"}) public String dashboard(Model model){
  model.addAttribute("income",service.total(TransactionType.INCOME)); model.addAttribute("expense",service.total(TransactionType.EXPENSE));
  model.addAttribute("balance",service.balance()); model.addAttribute("recent",service.getAll().stream().limit(5).toList()); return "dashboard";
 }
}