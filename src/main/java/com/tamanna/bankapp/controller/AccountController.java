package com.tamanna.bankapp.controller;
import java.math.BigDecimal;
import java.math.RoundingMode;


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

import com.tamanna.bankapp.Model.Transaction;
import com.tamanna.bankapp.dto.AccountRequestDTO;
import com.tamanna.bankapp.dto.AccountResponseDTO;
import com.tamanna.bankapp.dto.UpdateAccountRequestDTO;
import com.tamanna.bankapp.service.AccountService;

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

public AccountResponseDTO createAccount(@Valid @RequestBody AccountRequestDTO request) {
return service.createAccount(request);
}

@GetMapping
public List<AccountResponseDTO> getAllAccounts() {
return service.getAllAccounts();
}

@GetMapping("/{id}")
public AccountResponseDTO getAccount(@PathVariable Long id) {
return service.getAccount(id);
}

@PutMapping("/{id}")
public AccountResponseDTO updateAccount(@PathVariable Long id, @Valid @RequestBody UpdateAccountRequestDTO request) {
return service.updateAccount(id, request.getHolderName());
}

@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)
public void deleteAccount(@PathVariable Long id) {
service.deleteAccount(id);
}

// deposit, withdraw and transfer endpoints

@PostMapping("/{id}/deposit")
public AccountResponseDTO deposit(@PathVariable Long id, @RequestParam BigDecimal amount) {
return service.deposit(id, amount);
}

@PostMapping("/{id}/withdraw")
public AccountResponseDTO withdraw(@PathVariable Long id, @RequestParam BigDecimal amount) {
return service.withdraw(id, amount);
}

@PostMapping("/transfer")
public String transfer(@RequestParam Long fromId, @RequestParam Long toId, @RequestParam BigDecimal amount) {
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
