package bank.com.banking_app.service;

import bank.com.banking_app.dto.AccountDto;
import bank.com.banking_app.entity.Account;

import java.util.List;

public interface AccountService {

    Account createAccountDto(AccountDto account);

    AccountDto createAccount(AccountDto accountDto);

    AccountDto getAccountById(Long id);

    AccountDto deposit(Long id, double amount);

    AccountDto withdraw(Long id, double amount);

    List<AccountDto> getAllAccounts();

    void deleteAccount(Long id);

}











