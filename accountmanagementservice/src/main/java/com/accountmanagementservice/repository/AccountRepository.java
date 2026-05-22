package com.accountmanagementservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.accountmanagementservice.entity.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> 
{
    /**
     * Find the user account using the account number.
     * @param accountNumber
     * @return Account
     * @author shivam vishwakarma
     */
    Account findByAccountNumber(int accountNumber);

    /**
     * Count the number of account associated with the customer id.
     * @param customerId
     * @return long
     * @author shivam vishwakarma
     */
    long countByCustomerId(int customerId);

    /**
     * Delete the account using the customer id.
     * @param customerId
     * @return
     * @author shivam vishwakarma
     */
    int deleteByCustomerId(int customerId);
}
