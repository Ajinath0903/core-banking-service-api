package com.example.Core_Banking_Service.Service;

import com.example.Core_Banking_Service.Model.Entity.BankAccountEntity;

public interface AccountService {
    BankAccountEntity readBankAccountDetails(String accountNumber);
}
