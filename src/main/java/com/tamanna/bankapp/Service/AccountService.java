package com.tamanna.bankapp.Service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.tamanna.bankapp.Account;
import com.tamanna.bankapp.Repository.AccountRepository;
import jakarta.transaction.Transactional;
import com.tamanna.bankapp.Transaction;
import com.tamanna.bankapp.Repository.TransactionRepository;

// THE BRAIN
@Service
public class AccountService {

  private static final String ACCOUNT_NOT_FOUND = "Account not found";

  private final AccountRepository repository;
  private final TransactionRepository transactionRepository;

  public AccountService(AccountRepository repository, TransactionRepository transactionRepository) {
    this.repository = repository;
    this.transactionRepository = transactionRepository;
  }

  public Account createAccount(Account account) {
    return repository.save(account);
  }

  public List<Account> getAllAccounts() {
    return repository.findAll();
  }

  public Account getAccount(Long id) {
    return repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));
  }

  public Account updateAccount(Long id, String newHolderName) {
    if (newHolderName == null || newHolderName.isBlank()) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "holder name cannot be blank");
    }
    Account account = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));

    account.setHolderName(newHolderName);
    return repository.save(account);

  }

  public void deleteAccount(Long id) {
    Account account = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));

    if (account.getBalance() > 0) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "cannot delete account with remaining balance");
    }
    repository.delete(account);
  }

  // deposit, withdraw and transfer methods
  public Account deposit(Long id, double amount) {
    if (amount <= 0) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND);
    }
    Account account = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));

    account.setBalance(account.getBalance() + amount);
    Account saved = repository.save(account);
    transactionRepository.save(new Transaction(id, "DEPOSIT", amount));

    return saved;
  }

  public Account withdraw(Long id, double amount) {
    if (amount <= 0) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Withdrwal amount must be positive");
    }
    Account account = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));

    if (account.getBalance() < amount) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient Balance");
    }

    account.setBalance(account.getBalance() - amount);
    Account saved = repository.save(account);
    transactionRepository.save(new Transaction(id, "WITHDRAW", amount));
    return saved;
  }

  @Transactional
  public void transfer(Long fromId, Long toId, double amount) {
    if (amount <= 0) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Transfer amount must be positive");
    }

    if (fromId.equals(toId)) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "cannot tranfer to the same account");
    }

    Account fromAccount = repository.findById(fromId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));
    Account toAccount = repository.findById(toId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));

    if (fromAccount.getBalance() < amount) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient balance");
    }

    fromAccount.setBalance(fromAccount.getBalance() - amount);
    toAccount.setBalance(toAccount.getBalance() + amount);

    repository.save(fromAccount);
    repository.save(toAccount);

    transactionRepository.save(new Transaction(fromId, "Transfer out", amount));
    transactionRepository.save(new Transaction(toId, "tranfer in", amount));
  }

  public List<Transaction> getTransactionHistory(Long accountId) {
    if (!repository.existsById(accountId)) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND);
    }
    return transactionRepository.findByAccountIdOrderByTimestampDesc(accountId);
  }

  public List<Transaction> getAllTransactions() {
    return transactionRepository.findAll();
  }

}
