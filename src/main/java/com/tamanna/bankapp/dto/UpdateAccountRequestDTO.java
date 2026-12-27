package com.tamanna.bankapp.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateAccountRequestDTO {
  @NotBlank(message = "Holder name cannot be blank")
  private String holderName;

  public String getHolderName() {
    return holderName;
  }

  public void setHolderName(String holderName) {
    this.holderName = holderName;
  }
}
