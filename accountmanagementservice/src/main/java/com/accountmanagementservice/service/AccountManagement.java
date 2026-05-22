package com.accountmanagementservice.service;

import com.accountmanagementservice.dto.AccountDetailResponse;
import com.accountmanagementservice.dto.AddMoneyResponse;
import com.accountmanagementservice.dto.WithDrawMoneyResponse;
import com.accountmanagementservice.exception.AccountCreationException;
import com.accountmanagementservice.exception.AccountNumberNotFoundException;
import com.accountmanagementservice.exception.CustomerNotFoundException;
import com.accountmanagementservice.exception.InvalidCustomerDetailException;
import com.accountmanagementservice.exception.LowBalanceException;
import com.dto.AccountResponse;

public interface AccountManagement 
{
    /**
     * Method responsible for generating the account.
     * @param customerId
     * @param accountType
     * @param IFSC_Code
     * @return AccountResponse
     * @throws AccountCreationException
     * @author shivam vishwakarma
     */
    AccountResponse createAccount(int customerId, String accountType, String IFSC_Code) throws AccountCreationException;

    /**
     * Method responsible for adding money to account.
     * @param accountNumber
     * @param identificationNumber
     * @param amountToBeAdded
     * @return AddMoneyResponse
     * @throws InvalidCustomerDetailException
     * @throws CustomerNotFoundException
     * @throws AccountNumberNotFoundException
     * @author shivam vishwakarma
     */
    AddMoneyResponse addMoneyToAccountNumber(int accountNumber, String identificationNumber, long amountToBeAdded) throws InvalidCustomerDetailException, CustomerNotFoundException, AccountNumberNotFoundException;

    /**
     * Method responsible for withdrawing the money from the account.
     * @param accountNumber
     * @param identificationNumber
     * @param amountToBeWithDrawn
     * @return WithDrawMoneyResponse
     * @throws LowBalanceException
     * @throws InvalidCustomerDetailException
     * @throws AccountNumberNotFoundException
     * @throws CustomerNotFoundException
     * @author shivam vishwakarma
     */
    WithDrawMoneyResponse withDrawMoneyFromAccount(int accountNumber, String identificationNumber, long amountToBeWithDrawn) throws LowBalanceException, InvalidCustomerDetailException, AccountNumberNotFoundException, CustomerNotFoundException;

    /**
     * Method responsible for deleting all the account number associated with the customer id.
     * @param customerId
     * @author shivam vishwakarma
     */
    void deleteAllAccountNumberAssociatedWithCustomerId(int customerId);

    /**
     * Method responsible for deleting the account number.
     * @param identificationNumber
     * @param accountNumber
     * @return AccountResponse
     * @throws AccountNumberNotFoundException
     * @throws CustomerNotFoundException
     * @author shivam vishwakarma
     */
    AccountResponse deleteAccountNumber(String identificationNumber, int accountNumber) throws AccountNumberNotFoundException, CustomerNotFoundException;

    /**
     * Method responsible for getting the customer and account details.
     * @param accountNumber
     * @return AccountDetailResponse
     * @throws AccountNumberNotFoundException
     * @author shivam vishwakarma
     */
    AccountDetailResponse getAccountAndCustomerDetail(int accountNumber) throws AccountNumberNotFoundException;

    /**
     * Method responsible for creating the account of the existing user.
     * @param identificationID
     * @param accountType
     * @return AccountResponse
     * @throws AccountCreationException
     * @author shivam vishwakarma
     */
    AccountResponse generateAnotherAccountForExistingUser(String identificationID, String accountType) throws AccountCreationException;
}
