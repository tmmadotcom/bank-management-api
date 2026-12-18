package com.tamanna.bankapp.Repository;

// DATABASE TRANSLATOR
import org.springframework.data.jpa.repository.JpaRepository;

import com.tamanna.bankapp.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
