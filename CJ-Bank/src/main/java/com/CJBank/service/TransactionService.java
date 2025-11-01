package com.CJBank.service;

import com.CJBank.model.Account;
import com.CJBank.model.Transaction;
import com.CJBank.repository.AccountRepository;
import com.CJBank.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private AccountRepository accountRepository;

    //get all transaction history for an account
    public List<Transaction> getTransactionsByAccount(Long accountId) {
        return transactionRepository.findByAccountId(accountId);
    }

    //Transfer funds between accounts
    public void transferFunds(Long fromAccountId, Long toAccountId, Double amount){
            if (fromAccountId.equals(toAccountId)){
                throw new RuntimeException("Cant transfer funds in the same account!");
            }
            Account fromAcc = accountRepository.findById(fromAccountId).orElse(null);
            Account toAcc =accountRepository.findById(toAccountId).orElse(null);

        BigDecimal transferAmount =BigDecimal.valueOf(amount);
        if (fromAcc.getBalance().compareTo(transferAmount)< 0){
            throw new RuntimeException("Insuffiecient Balance");
        }
        //Deduct from Source
        fromAcc.setBalance(fromAcc.getBalance().subtract(transferAmount));
        //Add to Destination
        toAcc.setBalance(toAcc.getBalance().add(transferAmount));

        //create Transaction for sender
        Transaction debit =new Transaction();
        debit.setAccount(fromAcc);
        debit.setAmount(transferAmount);
        debit.setTimestamp(LocalDateTime.now());
        debit.setStatus("SUCCESS");
        debit.setTransactionType("DEBIT");

        //Create Transaction for Reciever
        Transaction credit =new Transaction();
        credit.setAccount(toAcc);
        credit.setAmount(transferAmount);
        credit.setTimestamp(LocalDateTime.now());
        credit.setStatus("SUCCESS");
        credit.setTransactionType("CREDIT");

        accountRepository.save(fromAcc);
        accountRepository.save(toAcc);
        transactionRepository.save(debit);
        transactionRepository.save(credit);

    }

}
