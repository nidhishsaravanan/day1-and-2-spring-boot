package com.example.finance.service;
import com.example.finance.model.FinanceTransaction;
import com.example.finance.model.TransactionType;
import com.example.finance.repository.FinanceTransactionRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class FinanceService {
    private final FinanceTransactionRepository repository;
    public FinanceService(FinanceTransactionRepository repository){this.repository=repository;}
    public List<FinanceTransaction> getAll(){return repository.findAllByOrderByTransactionDateDesc();}
    public FinanceTransaction getById(Long id){return repository.findById(id).orElseThrow();}
    public FinanceTransaction save(FinanceTransaction item){return repository.save(item);}
    public void delete(Long id){repository.deleteById(id);}
    public double total(TransactionType type){return getAll().stream().filter(t->t.getType()==type).mapToDouble(FinanceTransaction::getAmount).sum();}
    public double balance(){return total(TransactionType.INCOME)-total(TransactionType.EXPENSE);}
}