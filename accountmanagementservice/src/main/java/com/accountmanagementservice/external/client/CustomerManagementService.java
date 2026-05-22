package com.accountmanagementservice.external.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.dto.CustomerDTO;

@FeignClient(name="CUSTOMER-MANAGEMENT-SERVICE/customer_service")
public interface CustomerManagementService 
{
    /**
     * Controller responsible for returning the customer id from the customer management service.
     * @param identificationNumber
     * @return
     * @author shivam vishwakarma
     */
    @GetMapping("/api/v1/verify/{identificationNumber}")
    public int getCustomerID(@PathVariable String identificationNumber);

    /**
     * Controller responsible for returning the customer detail from the customer management service.
     * @param customerId
     * @return
     * @author shivam vishwakarma
     */
    @GetMapping("/api/v1/customer/{customerId}")
    public ResponseEntity<CustomerDTO>getCustomer(@PathVariable int customerId);

    /**
     * Controller responsible for calling a method which deletes a customer.
     * @param customerId
     * @return
     * @author shivam vishwakarma
     */
    @DeleteMapping("/api/v1/delete/{customerId}")
    public ResponseEntity<Void>deleteCustomerByCustomerId(@PathVariable int customerId);
}
