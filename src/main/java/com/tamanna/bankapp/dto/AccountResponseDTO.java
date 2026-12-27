package com.tamanna.bankapp.dto;

public class AccountResponseDTO {
  private final Long id;
  private final String holderName;
  private final double balance;

  public AccountResponseDTO(Long id, String holderName, double balance) {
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

  public double getBalance() {
    return balance;
  }
}
