package com.customermanagementservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.customermanagementservice.entity.Customer;


@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> 
{
    /**
     * Method finds the customer by email or Identification ID or Phone No.
     * @param email
     * @param identificationID
     * @param phoneNo
     * @return Customer
     * @author shivam vishwakarma
     */
    Customer findByEmailOrIdentificationIDOrPhoneNo(String email, String identificationID, String phoneNo);

    /**
     * Method find the customer with email and identification id.
     * @param email
     * @param identificationID
     * @return Customer
     * @author shivam vishwakarma
     */
    Customer findByEmailAndIdentificationID(String email, String identificationID);

   
    /**
     * Method find the customer using the identification id.
     * @param identificationID
     * @return Customer
     * @author shivam vishwakarma
     */
    Customer findByIdentificationID(String identificationID);
}
