package com.example.finance.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
@Entity
@Table(name="finance_transactions")
public class FinanceTransaction {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank(message="Please enter a title") private String title;
    @NotBlank(message="Please enter a category") private String category;
    @NotNull(message="Choose a transaction type") @Enumerated(EnumType.STRING) private TransactionType type;
    @NotNull(message="Amount is required") @DecimalMin(value="0.01", message="Amount must be greater than zero") private Double amount;
    @NotNull(message="Date is required") private LocalDate transactionDate;
    private String notes;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
    public TransactionType getType(){return type;} public void setType(TransactionType type){this.type=type;}
    public Double getAmount(){return amount;} public void setAmount(Double amount){this.amount=amount;}
    public LocalDate getTransactionDate(){return transactionDate;} public void setTransactionDate(LocalDate transactionDate){this.transactionDate=transactionDate;}
    public String getNotes(){return notes;} public void setNotes(String notes){this.notes=notes;}
}