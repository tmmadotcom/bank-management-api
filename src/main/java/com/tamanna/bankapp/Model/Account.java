package com.tamanna.bankapp.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

// DATABASE BLUEPRINT AND VALIDATION
@Entity
public class Account {

  // id, holder-name, and balance
  @Id
  // tells the database to automatically generate 1,2,3.. for new accounts(don't
  // have to pass ID manually)
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank
  private String holderName;

  @PositiveOrZero
  private Double balance;

  // used getter and setter methods
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getHolderName() {
    return holderName;
  }

  public void setHolderName(String holderName) {
    this.holderName = holderName;
  }

  public double getBalance() {
    return balance;

  }

  public void setBalance(double balance) {
    this.balance = balance;
  }
}
