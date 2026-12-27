package com.tamanna.bankapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tamanna.bankapp.Model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

  List<Transaction> findByAccountIdOrderByTimestampDesc(Long AccountId);
  List<Transaction> findAllByOrderByTimestampDesc();
}

