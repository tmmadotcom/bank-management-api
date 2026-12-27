package com.tamanna.bankapp.repository;

// DATABASE TRANSLATOR
import org.springframework.data.jpa.repository.JpaRepository;

import com.tamanna.bankapp.Model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
