package com.CJBank.service;

import com.CJBank.dto.AccountRequest;
import com.CJBank.dto.TransactionRequest;
import com.CJBank.model.Account;
import com.CJBank.model.Transaction;
import com.CJBank.model.User;
import com.CJBank.repository.AccountRepository;
import com.CJBank.repository.TransactionRepository;
import com.CJBank.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AccountService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private TransactionRepository transactionRepository;

    //create Account
    public Account createAccount(AccountRequest accountRequest){
     User user =userRepository.findById(accountRequest.getUserId()).orElse(null);

        Account account = new Account();
        account.setAccountNumber(UUID.randomUUID().toString().substring(0, 10));
        account.setAccountType(accountRequest.getAccountType());
        account.setUser(user);
        account.setBalance(BigDecimal.ZERO);
        account.setOpeningDate(LocalDateTime.now());
        return accountRepository.save(account);
    }

    //Get ALl Users
    public List<Account> getAllAccountsOfUser(Long userId){
        User user=userRepository.findById(userId).orElse(null);
        return user.getAccounts();
    }
    //Get Single  account by id
    public Account getAccountOfUserById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    //Deposit Money
    public Account deposit(Long accountId, TransactionRequest request){
        Account account =getAccountOfUserById(accountId);
        account.setBalance(account.getBalance().add(request.getAmount()));

        Transaction txn =new Transaction();
        txn.setAccount(account);
        txn.setAmount(request.getAmount());
        txn.setTransactionType("DEPOSIT");
        txn.setStatus("SUCCESS");
        txn.setTimestamp(LocalDateTime.now());

        transactionRepository.save(txn);
        return accountRepository.save(account);
    }

    //WITHDRAW MONEY
    public Account withdrawMoney(Long accountId, TransactionRequest request){
        Account acc =accountRepository.findById(accountId).orElse(null);
        if (acc.getBalance().compareTo(request.getAmount())< 0){
            throw new RuntimeException("Insufficient Balance!");
        }
        acc.setBalance(acc.getBalance().subtract(request.getAmount()));

        Transaction txn =new Transaction();
        txn.setAccount(acc);
        txn.setAmount(request.getAmount());
        txn.setTransactionType("WITHDRAWAL");
        txn.setStatus("SUCCESS");
        txn.setTimestamp(LocalDateTime.now());

        transactionRepository.save(txn);
        return accountRepository.save(acc);
    }


}
