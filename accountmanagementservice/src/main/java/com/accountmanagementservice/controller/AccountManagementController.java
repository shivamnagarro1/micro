package com.accountmanagementservice.controller;

import javax.security.auth.login.AccountNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.accountmanagementservice.dto.AccountDetailResponse;
import com.accountmanagementservice.dto.AddMoneyRequest;
import com.accountmanagementservice.dto.AddMoneyResponse;
import com.accountmanagementservice.dto.DeleteAccountRequest;
import com.accountmanagementservice.dto.NewAccountRequest;
import com.accountmanagementservice.dto.WithDrawMoneyRequest;
import com.accountmanagementservice.dto.WithDrawMoneyResponse;
import com.accountmanagementservice.exception.AccountCreationException;
import com.accountmanagementservice.exception.AccountNumberNotFoundException;
import com.accountmanagementservice.exception.CustomerNotFoundException;
import com.accountmanagementservice.exception.InvalidCustomerDetailException;
import com.accountmanagementservice.exception.LowBalanceException;
import com.accountmanagementservice.service.AccountManagement;
import com.dto.AccountRequest;
import com.dto.AccountResponse;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/account_service")
public class AccountManagementController 
{
    private AccountManagement accountManagement;

    /**
     * Controller responsible for calling a method which generates the account.
     * @param accountRequest
     * @return
     * @throws AccountCreationException
     * @author shivam vishwakarma
     */
    @PostMapping("/api/v1/generate_account")
    public AccountResponse generateAccount(@RequestBody AccountRequest accountRequest) throws AccountCreationException
    {
        System.out.println(accountRequest);
        AccountResponse response=accountManagement.createAccount
        (accountRequest.getCustomerId(), accountRequest.getAccountType(), accountRequest.getIfscCode());
        return response;
    }

    /**
     * Controller responsible for calling the method responsible for adding the money into the account.
     * @param addMoneyRequest
     * @return AddMoneyResponse
     * @throws InvalidCustomerDetailException
     * @throws CustomerNotFoundException
     * @throws AccountNumberNotFoundException
     * @author shivam vishwakarma
     */
    @PutMapping("/api/v1/add_money")
    public ResponseEntity<AddMoneyResponse>addMoneyToAccount(@RequestBody @Valid AddMoneyRequest addMoneyRequest) throws InvalidCustomerDetailException, CustomerNotFoundException, AccountNumberNotFoundException
    {
        return new ResponseEntity<AddMoneyResponse>
        (accountManagement.addMoneyToAccountNumber
        (addMoneyRequest.getAccountNumber(), addMoneyRequest.getIdentificationNumber(), addMoneyRequest.getAmountToBeAdded()), HttpStatus.CREATED);
    }

    /**
     * Controller responsible for calling a method which withdraw the money from the account.
     * @param withDrawMoneyRequest
     * @return WithDrawMoneyResponse
     * @throws InvalidCustomerDetailException
     * @throws LowBalanceException
     * @throws AccountNotFoundException
     * @throws AccountNumberNotFoundException
     * @throws CustomerNotFoundException
     * @author shivam vishwakarma
     */
    @PutMapping("/api/v1/withdraw_money")
    public ResponseEntity<WithDrawMoneyResponse>withDrawMoneyFromAccount(@RequestBody @Valid WithDrawMoneyRequest withDrawMoneyRequest) throws InvalidCustomerDetailException, LowBalanceException, AccountNotFoundException, AccountNumberNotFoundException, CustomerNotFoundException
    {
        return new ResponseEntity<WithDrawMoneyResponse>
        (accountManagement.withDrawMoneyFromAccount
        (withDrawMoneyRequest.getAccountNumber(), withDrawMoneyRequest.getIdentificationNumber(), withDrawMoneyRequest.getAmountToBeWithDrawn()), HttpStatus.CREATED);
    }

    /**
     * Controller responsible for calling the method which deletes all the account number.
     * @param customerId
     * @author shivam vishwakarma
     */
    @DeleteMapping("/api/v1/delete_all/{customerId}")
    public void deleteAllAccountByCustomerId(@PathVariable int customerId)
    {
        accountManagement.deleteAllAccountNumberAssociatedWithCustomerId(customerId);
    }

    /**
     * Controller responsible for calling the method which deletes the account.
     * @return AccountResponse
     * @throws AccountNumberNotFoundException
     * @throws CustomerNotFoundException
     * @author shivam vishwakarma
     */
    @DeleteMapping("/api/v1/delete")
    public ResponseEntity<AccountResponse>deleteAccountNumber(@RequestBody DeleteAccountRequest deleteAccountRequest) throws AccountNumberNotFoundException, CustomerNotFoundException
    {
        return new ResponseEntity<AccountResponse>
        (accountManagement.deleteAccountNumber
        (deleteAccountRequest.getIdentificationNumber(), deleteAccountRequest.getAccountNumber()), HttpStatus.ACCEPTED);
    }

    /**
     * Controller responsible for calling the method which retrives
     * the account and customer detail.
     * @param accountNumber
     * @return AccountDetailResponse
     * @throws AccountNumberNotFoundException
     * @author shivam vishwakarma
     */
    @GetMapping("/api/v1/{accountNumber}")
    public ResponseEntity<AccountDetailResponse>getAccountDetail(@PathVariable int accountNumber) throws AccountNumberNotFoundException
    {
        return new ResponseEntity<AccountDetailResponse>
        (accountManagement.getAccountAndCustomerDetail(accountNumber), HttpStatus.FOUND);
    }

    /**
     * Controller responsible for calling the method which open the account
     * of the existing user.
     * @param newAccountRequest
     * @return AccountResponse
     * @throws AccountCreationException
     * @author shivam vishwakarma
     */
    @PostMapping("/api/v1/generate_new_account")
    public ResponseEntity<AccountResponse>openAccountForExistingUser(@RequestBody @Valid NewAccountRequest newAccountRequest) throws AccountCreationException
    {
        return new ResponseEntity<AccountResponse>
        (accountManagement.generateAnotherAccountForExistingUser
        (newAccountRequest.getIdentificationID(), newAccountRequest.getAccountType()), HttpStatus.CREATED);
    }
}
