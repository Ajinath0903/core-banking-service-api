package com.example.Core_Banking_Service.ServiceImpl;

import com.example.Core_Banking_Service.Model.Dto.BankAccount;
import com.example.Core_Banking_Service.Model.Entity.BankAccountEntity;
import com.example.Core_Banking_Service.Repository.BankAccountRepository;
import com.example.Core_Banking_Service.Service.AccountService;

public class BankAccountServiceImpl implements AccountService {

    private BankAccountRepository repository;

    @Override
    public BankAccountEntity readBankAccountDetails(String accountNumber) {
      BankAccountEntity bankAccount = repository.findByBankAccountNumber(accountNumber);

        return bankAccount;
    }
}
