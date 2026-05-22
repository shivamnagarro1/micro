package com.customermanagementservice.controller;

import java.util.List;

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
import com.customermanagementservice.dto.CustomerAddResponse;
import com.customermanagementservice.dto.CustomerDto;
import com.customermanagementservice.dto.CustomerManagementRequest;
import com.customermanagementservice.dto.DeleteCustomerRequest;
import com.customermanagementservice.dto.DeleteCustomerResponse;
import com.customermanagementservice.dto.SuccessResponse;
import com.customermanagementservice.exception.CustomerAlreadyExistException;
import com.customermanagementservice.exception.CustomerDetailUpdateException;
import com.customermanagementservice.exception.InvalidRequestBodyException;
import com.customermanagementservice.exception.MappingException;
import com.customermanagementservice.exception.NoCustomerFoundException;
import com.customermanagementservice.service.CustomerManagement;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/customer_service")
public class CustomerManagementController 
{
    private CustomerManagement customerManagement;

    /**
     * Controller responsible for calling the method which adds/register
     * the customer.
     * @param customerRequest
     * @return CustomerAddResponse
     * @author shivam vishwakarma
     * @throws InvalidRequestBodyException 
     * @throws CustomerAlreadyExistException 
     * @throws Exception 
     */
    @PostMapping("/api/v1/add_customer")
    public ResponseEntity<CustomerAddResponse>addCustomer
    (@RequestBody @Valid CustomerManagementRequest customerRequest) throws InvalidRequestBodyException, CustomerAlreadyExistException
    {
        if(customerRequest!=null)
        {
            return new ResponseEntity<CustomerAddResponse>
            (customerManagement.addCustomer(customerRequest), HttpStatus.CREATED);
        }
        throw new InvalidRequestBodyException("Invalid Add Customer Request Body");
    }

    /**
     * Controller responsible for calling the method which returns
     * all the registered customer.
     * @return List<CustomerDto>
     * @author shivam vishwakarma
     */
    @GetMapping("/api/v1/get_customers")
    public ResponseEntity<List<CustomerDto>>getAllCustomer()
    {
        return new ResponseEntity<>
        (customerManagement.getAllCustomer(), HttpStatus.OK);
    }

    /**
     * Controller responsible for calling the method which is responsible
     * for calling the method which returns the particular customer
     * provided customerid.
     * @param customerId
     * @return CustomerDto
     * @throws NoCustomerFoundException
     * @author shivam vishwakarma
     */
    @GetMapping("/api/v1/customer/{customerId}")
    public ResponseEntity<CustomerDto>getCustomer(@PathVariable int customerId) throws NoCustomerFoundException
    {
        return new ResponseEntity<CustomerDto>
        (customerManagement.getCustomer(customerId), HttpStatus.OK);
    }


    /**
     * Controller responsible for calling the method which returns the customer ID.
     * @param identificationNumber
     * @return customerID
     * @throws NoCustomerFoundException
     * @author shivam vishwakarma
     */
    @GetMapping("/api/v1/verify/{identificationNumber}")
    public int getCustomerID(@PathVariable String identificationNumber) throws NoCustomerFoundException
    {
        return customerManagement.retrieveCustomerID(identificationNumber);
    }


    /**
     * Controller responsible for calling the delete method which deletes the customer.
     * @param deleteCustomerRequest
     * @return DeleteCustomerResponse
     * @throws NoCustomerFoundException
     * @author shivam vishwakarma
     */
    @DeleteMapping("/api/v1/delete")
    public ResponseEntity<DeleteCustomerResponse>deleteCustomer(@RequestBody DeleteCustomerRequest deleteCustomerRequest) throws NoCustomerFoundException
    {
        return new ResponseEntity<DeleteCustomerResponse>
        (customerManagement.deleteCustomer(deleteCustomerRequest.getIdentificationID(),deleteCustomerRequest.getEmail()), HttpStatus.OK);
    }

    /**
     * Controller responsible for calling the method responsible for deleting the customer
     * by id.
     * @param customerId
     * @return
     * @throws NoCustomerFoundException
     * @throws MappingException
     * @author shivam vishwakarma
     */
    @DeleteMapping("/api/v1/delete/{customerId}")
    public ResponseEntity<Void>deleteCustomerByCustomerId(@PathVariable int customerId) throws NoCustomerFoundException, MappingException
    {
        customerManagement.deleteCustomerByCustomerId(customerId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    /**
     * Controller responsible for calling the method which update the customer details.
     * @param customerId
     * @param customerManagementRequest
     * @return SuccessResponse.
     * @throws NoCustomerFoundException
     * @throws CustomerDetailUpdateException
     * @author shivam vishwakarma
     */
    @PutMapping("/api/v1/update/{customerId}")
    public ResponseEntity<SuccessResponse>updateCustomerDetail(@PathVariable int customerId, @RequestBody @Valid CustomerManagementRequest customerManagementRequest) throws NoCustomerFoundException, CustomerDetailUpdateException
    {
        return new ResponseEntity<SuccessResponse>
        (customerManagement.updateCustomer(customerId, customerManagementRequest), HttpStatus.OK);
    }
}
