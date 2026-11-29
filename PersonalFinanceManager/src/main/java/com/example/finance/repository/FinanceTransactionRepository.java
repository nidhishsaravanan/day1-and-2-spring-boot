package com.example.finance.repository;
import com.example.finance.model.FinanceTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface FinanceTransactionRepository extends JpaRepository<FinanceTransaction,Long> {
    List<FinanceTransaction> findAllByOrderByTransactionDateDesc();
}