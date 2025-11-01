package com.CJBank.controller;

import com.CJBank.dto.AccountRequest;
import com.CJBank.dto.TransactionRequest;
import com.CJBank.model.Account;
import com.CJBank.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @PostMapping("/create")
    public Account createAccount(@RequestBody AccountRequest accountRequest){
        return accountService.createAccount(accountRequest);
    }
    @PostMapping("/{id}/withdraw")
    public Account withdraw(@PathVariable Long id, @RequestBody TransactionRequest request) {
        return accountService.withdrawMoney(id, request);
    }
    @PostMapping("/{id}/deposit")
    public Account deposit(@PathVariable Long id, @RequestBody TransactionRequest request) {
        return accountService.deposit(id, request);
    }
    @GetMapping("/user/{userId}")
    public List<Account> getAllUserAccounts(@PathVariable Long userId){
        return accountService.getAllAccountsOfUser(userId);
    }
    @GetMapping("/{id}")
    public Account getAccount(@PathVariable Long id){
        return accountService.getAccountOfUserById(id);
    }

}
