package com.tamanna.bankapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class AccountRequestDTO {
  @NotBlank(message = "Holder name is required")
  private String holderName;
  
  @NotNull(message="Balance is required")
  @PositiveOrZero(message="Balance can not be negative")
  private Double balance;

  public String getHolderName() {
    return holderName;
  }

  public void setHolderName(String holderName) {
    this.holderName = holderName;
  }

  public Double getBalance() {
    return balance;
  }

  public void setBalance(Double balance) {
    this.balance = balance;
  }
}
