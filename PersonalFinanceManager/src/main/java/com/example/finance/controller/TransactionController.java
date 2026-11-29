package com.example.finance.controller;
import com.example.finance.model.FinanceTransaction;
import com.example.finance.model.TransactionType;
import com.example.finance.service.FinanceService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/transactions")
public class TransactionController {
 private final FinanceService service; public TransactionController(FinanceService service){this.service=service;}
 @GetMapping public String list(Model model){model.addAttribute("transactions",service.getAll()); return "transactions";}
 @GetMapping("/add") public String addForm(Model model){model.addAttribute("transaction",new FinanceTransaction()); model.addAttribute("types",TransactionType.values()); return "transaction-form";}
 @PostMapping("/save") public String save(@Valid @ModelAttribute("transaction") FinanceTransaction transaction, BindingResult result, Model model){
  if(result.hasErrors()){model.addAttribute("types",TransactionType.values());return "transaction-form";} service.save(transaction); return "redirect:/transactions";
 }
 @GetMapping("/edit/{id}") public String edit(@PathVariable Long id, Model model){model.addAttribute("transaction",service.getById(id));model.addAttribute("types",TransactionType.values());return "transaction-form";}
 @PostMapping("/delete/{id}") public String delete(@PathVariable Long id, RedirectAttributes attrs){service.delete(id);attrs.addFlashAttribute("message","Transaction deleted.");return "redirect:/transactions";}
}