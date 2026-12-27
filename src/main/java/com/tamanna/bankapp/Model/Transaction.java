package com.tamanna.bankapp.Model;

import java.time.LocalDateTime;
import java.time.ZoneId;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions")
public class Transaction {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private Long accountId;
  private String type;
  private double amount;
  private LocalDateTime timestamp;

  public Transaction() {
    // empty constructor to read row from SQl
  }

  public Transaction(Long accountId, String type, double amount) {
    this.accountId = accountId;
    this.type = type;
    this.amount = amount;
    this.timestamp = LocalDateTime.now(ZoneId.systemDefault());
  }

  public Long getId() {
    return id;
  }

  public Long getAccountId() {
    return accountId;
  }

  public String getType() {
    return type;
  }

  public double getAmount() {
    return amount;
  }

  public LocalDateTime getTimestamp() {
    return timestamp;
  }
}
