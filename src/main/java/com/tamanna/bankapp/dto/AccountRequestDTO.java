package com.tamanna.bankapp.dto;
import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;



public class AccountRequestDTO {
  @NotBlank(message = "Holder name is required")
  private String holderName;
  
  @NotNull(message="Balance is required")
  @PositiveOrZero(message="Balance can not be negative")
  private BigDecimal balance;

  public String getHolderName() {
    return holderName;
  }

  public void setHolderName(String holderName) {
    this.holderName = holderName;
  }

  public BigDecimal getBalance() {
    return balance;
  }

  public void setBalance(BigDecimal balance) {
    this.balance = balance;
  }
}
