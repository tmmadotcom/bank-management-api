package com.tamanna.bankapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tamanna.bankapp.Transaction;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

  List<Transaction> findByAccountIdOrderByTimestampDesc(Long accountId);
}
