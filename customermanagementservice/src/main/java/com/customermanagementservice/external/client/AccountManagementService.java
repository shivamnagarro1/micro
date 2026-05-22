package com.customermanagementservice.external.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.dto.AccountRequest;
import com.dto.AccountResponse;


@FeignClient(name="ACCOUNT-MANAGEMENT-SERVICE/account_service")
public interface AccountManagementService 
{
    /**
     * Account Management Service controller responsible calling a method which generates the account number.
     * @param accountRequest
     * @return AccountResponse
     * @author shivam vishwakarma
     */
    @PostMapping("/api/v1/generate_account")
    AccountResponse generateAccount(AccountRequest accountRequest);


    /**
     * Account Management Service Controller responsible for calling a method which deletes 
     * all the account number associated with the customer id.
     * @param customerId
     * @author shivam vishwakarma
     */
    @DeleteMapping("/api/v1/delete_all/{customerId}")
    void deleteAllAccountByCustomerId(@PathVariable int customerId);
}
