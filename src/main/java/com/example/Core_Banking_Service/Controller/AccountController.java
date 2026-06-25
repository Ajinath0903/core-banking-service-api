package com.example.Core_Banking_Service.Controller;

import com.example.Core_Banking_Service.Service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v1/accounts")

public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/bank-account/{account_number}")
    public ResponseEntity getBankAccountDetails(@PathVariable String accountNumber){

        return ResponseEntity.ok(accountService.readBankAccountDetails(accountNumber));
    }

}
