package com.example.Core_Banking_Service.Repository;

import com.example.Core_Banking_Service.Model.Dto.BankAccount;
import com.example.Core_Banking_Service.Model.Entity.BankAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankAccountRepository extends JpaRepository<BankAccountEntity, Long> {
    BankAccountEntity findByBankAccountNumber(String accountNumber);
}
