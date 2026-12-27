package com.tamanna.bankapp.service;
import java.math.BigDecimal;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.tamanna.bankapp.Model.Account;
import com.tamanna.bankapp.Model.Transaction;
import com.tamanna.bankapp.dto.AccountRequestDTO;
import com.tamanna.bankapp.dto.AccountResponseDTO;
import com.tamanna.bankapp.repository.AccountRepository;
import com.tamanna.bankapp.repository.TransactionRepository;

import jakarta.transaction.Transactional;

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

  private AccountResponseDTO tResponseDTO(Account account) {
    return new AccountResponseDTO(account.getId(), account.getHolderName(), account.getBalance());
  }

  public AccountResponseDTO createAccount(AccountRequestDTO request) {
    Account account = new Account();
    account.setHolderName(request.getHolderName().trim());
    account.setBalance(request.getBalance());
    return tResponseDTO(repository.save(account));
  }

  public List<AccountResponseDTO> getAllAccounts() {
    return repository.findAll().stream()
        .map(this::tResponseDTO)
        .toList();
  }

  public AccountResponseDTO getAccount(Long id) {
    Account account = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));
    return tResponseDTO(account);
  }

  public AccountResponseDTO updateAccount(Long id, String newHolderName) {
    if (newHolderName == null || newHolderName.isBlank()) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "holder name cannot be blank");
    }
    Account account = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));

    account.setHolderName(newHolderName.trim());
    return tResponseDTO(repository.save(account));

  }

  public void deleteAccount(Long id) {
    Account account = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));

    if (account.getBalance().compareTo(BigDecimal.ZERO)>0) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "cannot delete account with remaining balance");
    }
    repository.delete(account);
  }

  // deposit, withdraw and transfer methods
  @Transactional
  public AccountResponseDTO deposit(Long id, BigDecimal amount) {
    if (amount == null || amount.compareTo(BigDecimal.ZERO)<= 0)  {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Deposit amount must be positive");
    }
    Account account = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));

    account.setBalance(account.getBalance().add(amount));
    Account saved = repository.save(account);
    transactionRepository.save(new Transaction(id, "DEPOSIT", amount));

    return tResponseDTO(saved);
  }

  @Transactional
  public AccountResponseDTO withdraw(Long id, BigDecimal amount) {
    if (amount == null || amount.compareTo(BigDecimal.ZERO)<= 0)  {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Withdrawal amount must be positive");
    }
    Account account = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));

    if (account.getBalance().compareTo(amount)<0) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient Balance");
    }

    account.setBalance(account.getBalance().subtract(amount));
    Account saved = repository.save(account);
    transactionRepository.save(new Transaction(id, "WITHDRAW", amount));
    return tResponseDTO(saved);
  }

 @Transactional
  public void transfer(Long fromId, Long toId, BigDecimal amount) {
    if (amount == null  || amount.compareTo(BigDecimal.ZERO) <= 0)  {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Transfer amount must be positive");
    }

    if (fromId.equals(toId)) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "cannot transfer to the same account");
    }

    Account fromAccount = repository.findById(fromId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));
    Account toAccount = repository.findById(toId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND));

    if (fromAccount.getBalance().compareTo(amount) <0) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient balance");
    }

    fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
    toAccount.setBalance(toAccount.getBalance().add(amount));

    repository.save(fromAccount);
    repository.save(toAccount);

    transactionRepository.save(new Transaction(fromId, "TRANSFER_OUT", amount));
transactionRepository.save(new Transaction(toId, "TRANSFER_IN", amount));
  }

  public List<Transaction> getTransactionHistory(Long accountId) {
    if (!repository.existsById(accountId)) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, ACCOUNT_NOT_FOUND);
    }
    return transactionRepository.findByAccountIdOrderByTimestampDesc(accountId);
  }

  public List<Transaction> getAllTransactions() {
  return transactionRepository.findAllByOrderByTimestampDesc();
}

}
