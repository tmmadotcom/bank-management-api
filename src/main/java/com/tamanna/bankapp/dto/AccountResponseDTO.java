package com.tamanna.bankapp.dto;

import java.math.BigDecimal;

public class AccountResponseDTO {
  private final Long id;
  private final String holderName;
  private final BigDecimal balance;

  public AccountResponseDTO(Long id, String holderName, BigDecimal balance) {
    this.id = id;
    this.holderName = holderName;
    this.balance = balance;
  }

  public Long getId() {
    return id;
  }

  public String getHolderName() {
    return holderName;
  }

  public BigDecimal getBalance() {
    return balance;
  }
}
