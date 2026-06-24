package com.example.Core_Banking_Service.Model.Dto;

import com.example.Core_Banking_Service.Model.AccountStatus;
import com.example.Core_Banking_Service.Model.AccountType;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BankAccount {
    private Long id;
    private String number;
    private AccountType type;
    private AccountStatus status;
    private BigDecimal availableBalance;
    private BigDecimal actualBalance;
    private User user;
}
