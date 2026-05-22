package com.customermanagementservice.service;

import java.util.List;

import com.customermanagementservice.dto.CustomerAddResponse;
import com.customermanagementservice.dto.CustomerDto;
import com.customermanagementservice.dto.CustomerManagementRequest;
import com.customermanagementservice.dto.DeleteCustomerResponse;
import com.customermanagementservice.dto.SuccessResponse;
import com.customermanagementservice.exception.CustomerAlreadyExistException;
import com.customermanagementservice.exception.CustomerDetailUpdateException;
import com.customermanagementservice.exception.MappingException;
import com.customermanagementservice.exception.NoCustomerFoundException;

public interface CustomerManagement 
{
    /**
     * Method responsible for adding the customer.
     * @param request
     * @author shivam vishwakarma
     * @throws CustomerAlreadyExistException 
     */
    CustomerAddResponse addCustomer(CustomerManagementRequest request) throws CustomerAlreadyExistException;

    /**
     * Method responsible for returning all the customers.
     * @return List<CustomerDto>
     * @author shivam vishwakarma
     */
    List<CustomerDto> getAllCustomer();

    /**
     * Method responsible for returning the particular customer
     * using the customer id.
     * @param customerId
     * @return CustomerDto
     * @author shivam vishwakarma
     * @throws NoCustomerFoundException 
     */
    CustomerDto getCustomer(int customerId) throws NoCustomerFoundException;


    /**
     * Method responsible for retriving the customer using the customer id.
     * @param identificationNumber
     * @return int
     * @throws NoCustomerFoundException
     * @author shivam vishwakarma
     */
    int retrieveCustomerID(String identificationNumber) throws NoCustomerFoundException;

    /**
     * Method resposible for updating the customer detail.
     * @param customerId
     * @param customerManagementRequest
     * @return SuccessResponse
     * @throws NoCustomerFoundException
     * @throws CustomerDetailUpdateException
     * @author shivam vishwakarma
     */
    SuccessResponse updateCustomer(int customerId, CustomerManagementRequest customerManagementRequest) throws NoCustomerFoundException, CustomerDetailUpdateException;

    /**
     * Method responsible for deleting the customer
     * @param identificationNumber
     * @param email
     * @return DeleteCustomerResponse
     * @throws NoCustomerFoundException
     * @author shivam vishwakarma
     */
    DeleteCustomerResponse deleteCustomer(String identificationNumber, String email) throws NoCustomerFoundException;

    /**
     * Method responsible for deleting the customer using the customer id.
     * @param customerId
     * @throws NoCustomerFoundException
     * @throws MappingException
     * @author shivam vishwakarma
     */
    void deleteCustomerByCustomerId(int customerId) throws NoCustomerFoundException, MappingException;
}
