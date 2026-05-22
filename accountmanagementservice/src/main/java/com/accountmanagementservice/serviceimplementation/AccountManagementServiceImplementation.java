package com.accountmanagementservice.serviceimplementation;

import java.util.Date;
import java.util.Random;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.accountmanagementservice.dto.AccountDetailResponse;
import com.accountmanagementservice.dto.AddMoneyResponse;
import com.accountmanagementservice.dto.WithDrawMoneyResponse;
import com.accountmanagementservice.entity.Account;
import com.accountmanagementservice.exception.AccountCreationException;
import com.accountmanagementservice.exception.AccountNumberNotFoundException;
import com.accountmanagementservice.exception.CustomerNotFoundException;
import com.accountmanagementservice.exception.InvalidCustomerDetailException;
import com.accountmanagementservice.exception.LowBalanceException;
import com.accountmanagementservice.external.client.CustomerManagementService;
import com.accountmanagementservice.repository.AccountRepository;
import com.accountmanagementservice.service.AccountManagement;
import com.dto.AccountResponse;
import com.dto.CustomerDTO;

import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
@AllArgsConstructor
public class AccountManagementServiceImplementation implements AccountManagement
{
    private AccountRepository accountRepository;

    private ModelMapper modelMapper;

    private CustomerManagementService customerManagementService;

    // public AccountManagementServiceImplementation
    // (AccountRepository accountRepository, ModelMapper modelMapper,CustomerManagementService customerManagementService)
    // {
    //     this.accountRepository=accountRepository;
    //     this.modelMapper=modelMapper;
    //     this.customerManagementService=customerManagementService;
    // }

    @Override
    @Transactional
    public AccountResponse createAccount(int customerId, String accountType, String IFSC_Code) throws AccountCreationException 
    {
        log.info("Account Creation Started");

        int accountNumber=new Random().nextInt(900_000_000) + 100_000_000;

        Account account=Account.builder()
                        .customerId(customerId)
                        .accountNumber(accountNumber)
                        .accountType(accountType)
                        .ifscCode(IFSC_Code)
                        .balance(0L)
                        .createdAt(new Date())
                        .build();
        
        log.info("Account Object Created");

        if(account!=null)
        {
            log.info("Account details is being saved");
            AccountResponse accountResponse=modelMapper.map
            (accountRepository.save(account), AccountResponse.class);
            
            log.info("Account details saved");
            return accountResponse;
        }
        log.info("Something went wrong");
        throw new AccountCreationException("Something went wrong while creating the account");
    }

    @Override
    @Transactional
    public AddMoneyResponse addMoneyToAccountNumber(int accountNumber, String identificationNumber,
            long amountToBeAdded) throws InvalidCustomerDetailException, CustomerNotFoundException, AccountNumberNotFoundException 
    {
        log.info("addMoneyToAccountNumber method called");
        int customerId=customerManagementService.getCustomerID(identificationNumber);
        Account account=accountRepository.findByAccountNumber(accountNumber);
        if(account!=null)
        {
            if(customerId==account.getCustomerId())
            {
                log.info("setting the balance");
                account.setBalance(account.getBalance()+amountToBeAdded);
                accountRepository.save(account);
                AddMoneyResponse addMoneyResponse=AddMoneyResponse.builder()
                                                    .accountNumber(accountNumber)
                                                    .amountAdded(amountToBeAdded)
                                                    .totalAvailableAmount(account.getBalance())
                                                    .build();

                log.info("returning the response");
                return addMoneyResponse;
            }
            throw new InvalidCustomerDetailException("Invalid Customer Detail");
        }
        throw new AccountNumberNotFoundException("Account Doesn't Exist of the user");
    }

    @Override
    @Transactional
    public WithDrawMoneyResponse withDrawMoneyFromAccount(int accountNumber, String identificationNumber,
            long amountToBeWithDrawn) throws LowBalanceException, InvalidCustomerDetailException, AccountNumberNotFoundException, CustomerNotFoundException 
    {
        log.info("withDrawMoneyFromAccount method called");
        int customerId=customerManagementService.getCustomerID(identificationNumber);
        Account account=accountRepository.findByAccountNumber(accountNumber);
        if(account!=null)
        {
            log.info("Matching the customer id");
            if(customerId==account.getCustomerId())
            {
                log.info("checking the balance condition");
                if(account.getBalance()>=amountToBeWithDrawn)
                {
                    log.info("setting and saving into the DB");
                    account.setBalance(account.getBalance()-amountToBeWithDrawn);
                    accountRepository.save(account);

                    log.info("creating and setting the response object");
                    WithDrawMoneyResponse withDrawMoneyResponse=WithDrawMoneyResponse.builder()
                                                    .accountNumber(accountNumber)
                                                    .amountWithDrawn(amountToBeWithDrawn)
                                                    .totalAvailableAmount(account.getBalance())
                                                    .build();

                
                    log.info("returning the response");
                    return withDrawMoneyResponse;
                }
                throw new LowBalanceException("Low Balanace");
            }
            throw new InvalidCustomerDetailException("Invalid Customer Details");
        }
        throw new AccountNumberNotFoundException("Account Number Doesn't Exist");
    }

    @Override
    public void deleteAllAccountNumberAssociatedWithCustomerId(int customerId) 
    {
        log.info("deleteAllAccountNumberAssociatedWithCustomerId method called");
        accountRepository.deleteByCustomerId(customerId);
    }

    @Override
    @Transactional
    public AccountResponse deleteAccountNumber(String identificationNumber, int accountNumber) throws AccountNumberNotFoundException, CustomerNotFoundException
    {
        log.info("deleteAccountNumber method called");
        int customerId=customerManagementService.getCustomerID(identificationNumber);
        Account account=accountRepository.findByAccountNumber(accountNumber);
        if(account!=null)
        {
            log.info("checking the customer id");
            if(customerId==account.getCustomerId())
            {
                log.info("mapping into the AccountResponse");
                AccountResponse response=modelMapper.map(account, AccountResponse.class);

                log.info("deleting the account");
                accountRepository.deleteById(account.getId());

                log.info("getting the count of the account associated with customer");
                long accountCountAssociatedWithCustomerId=accountRepository.countByCustomerId(customerId);
                System.out.println(accountCountAssociatedWithCustomerId);
                if(accountCountAssociatedWithCustomerId==0)
                {
                    log.info("deleting the customer");
                    customerManagementService.deleteCustomerByCustomerId(customerId);
                }
                log.info("returning the response");
                return response;
            }
            throw new CustomerNotFoundException("Invalid Customer Detail");
        }
        throw new AccountNumberNotFoundException("Account No Doesn't Exist");
    }

    @Override
    public AccountDetailResponse getAccountAndCustomerDetail(int accountNumber) throws AccountNumberNotFoundException 
    {
        log.info("getAccountAndCustomerDetail method called");
        Account account=accountRepository.findByAccountNumber(accountNumber);
        if(account!=null)
        {
            log.info("calling the getCustomer controller of customer management service");
            ResponseEntity<CustomerDTO>customerDetail=customerManagementService.getCustomer(account.getCustomerId());
            if(customerDetail.getStatusCode().is2xxSuccessful())
            {
                log.info("retriving the body from the response");
                CustomerDTO customer=customerDetail.getBody();
                if(customer!=null)
                {
                    log.info("creating and setting a AccountDetailResponse object");
                    AccountDetailResponse accountDetailResponse=AccountDetailResponse.builder()
                                                .accountDetail(account)
                                                .customerDetail(customer)
                                                .build();

                    log.info("returning the response");
                    return accountDetailResponse;
                }
            }
        }
        throw new AccountNumberNotFoundException("Account Number Doesn't Exist");
    }

    @Override
    public AccountResponse generateAnotherAccountForExistingUser(String identificationID, String accountType) throws AccountCreationException 
    {
        log.info("generateAnotherAccountForExistingUser");
        int customerId=customerManagementService.getCustomerID(identificationID);

        log.info("createAccount Method called");
        AccountResponse accountResponse=createAccount(customerId, accountType, "SBIN00900");

        log.info("Returning the response");
        return accountResponse;
    }
}
