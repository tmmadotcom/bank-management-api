package com.tamanna.bankapp.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.tamanna.bankapp.Account;
import com.tamanna.bankapp.Transaction;
import com.tamanna.bankapp.Service.AccountService;

import jakarta.validation.Valid;

// API ENDPOINTS
@RestController
@RequestMapping("/accounts")
public class AccountController {

  private final AccountService service;

  public AccountController(AccountService service) {
    this.service = service;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)

  public Account create(@Valid @RequestBody Account account) {
    return service.createAccount(account);
  }

  @GetMapping
  public List<Account> getAll() {
    return service.getAllAccounts();
  }

  @GetMapping("/{id}")
  public Account getOne(@PathVariable Long id) {
    return service.getAccount(id);
  }

  @PutMapping("/{id}")
  public Account updateAccount(@PathVariable Long id, @RequestBody Account updatedAccount) {
    return service.updateAccount(id, updatedAccount.getHolderName());
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteAccount(@PathVariable Long id) {
    service.deleteAccount(id);
  }

  // deposit, withdraw and transfer endpoints

  @PostMapping("/{id}/deposit")
  public Account deposit(@PathVariable Long id, @RequestParam double amount) {
    return service.deposit(id, amount);
  }

  @PostMapping("/{id}/withdraw")
  public Account withdraw(@PathVariable Long id, @RequestParam double amount) {
    return service.withdraw(id, amount);
  }

  @PostMapping("/transfer")
  public String transfer(@RequestParam Long fromId, @RequestParam Long toId, @RequestParam double amount) {
    service.transfer(fromId, toId, amount);
    return "Transfer successful";
  }

  @GetMapping("/{id}/transactions")
  public List<Transaction> getTransactions(@PathVariable Long id) {
    return service.getTransactionHistory(id);
  }

  @GetMapping("/transactions")
  public List<Transaction> getAllTransactions() {
    return service.getAllTransactions();
  }

}
