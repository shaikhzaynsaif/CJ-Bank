package com.CJBank.controller;

import com.CJBank.model.Transaction;
import com.CJBank.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    //Get all transactions of an ACC
    @GetMapping("account/{accountId}")
    public List<Transaction> gettAllTransactionsOfAnAcc(@PathVariable Long accountId){
        return transactionService.getTransactionsByAccount(accountId);
    }
    //Transfer funds between account
    @PostMapping("/transfer")
    public String transfer(@RequestParam Long fromAccountId,
                           @RequestParam Long toAccountId,
                           @RequestParam Double amount) {
        transactionService.transferFunds(fromAccountId, toAccountId, amount);
        return "Transaction Successful!";
    }

}
