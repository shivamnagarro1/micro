package com.customermanagementservice.serviceimplementation;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.customermanagementservice.dto.CustomerAddResponse;
import com.customermanagementservice.dto.CustomerDto;
import com.customermanagementservice.dto.CustomerManagementRequest;
import com.customermanagementservice.dto.DeleteCustomerResponse;
import com.customermanagementservice.dto.SuccessResponse;
import com.customermanagementservice.entity.Customer;
import com.customermanagementservice.entity.OldCustomer;
import com.customermanagementservice.exception.CustomerAlreadyExistException;
import com.customermanagementservice.exception.CustomerDetailUpdateException;
import com.customermanagementservice.exception.MappingException;
import com.customermanagementservice.exception.NoCustomerFoundException;
import com.customermanagementservice.external.client.AccountManagementService;
import com.customermanagementservice.repository.CustomerRepository;
import com.customermanagementservice.repository.OldCustomerRepository;
import com.customermanagementservice.service.CustomerManagement;
import com.dto.AccountRequest;
import com.dto.AccountResponse;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
@AllArgsConstructor
public class CustomerManagementImplementation implements CustomerManagement
{
    private CustomerRepository customerRepository;
    private ModelMapper modelMapper;
    private AccountManagementService accountManagementService;
    private OldCustomerRepository oldCustomerRepository;

    @Override
    @Transactional
    public CustomerAddResponse addCustomer(CustomerManagementRequest request) throws CustomerAlreadyExistException
    {
        log.info("add customer method called");

        Customer retrievedCustomer=customerRepository.findByEmailOrIdentificationIDOrPhoneNo
        (request.getEmail(), request.getIdentificationID(), request.getPhoneNo());
        System.out.println(retrievedCustomer);
        if(retrievedCustomer==null)
        {
            Customer customer=Customer.builder()
                        .firstName(request.getFirstName())
                        .lastName(request.getLastName())
                        .email(request.getEmail())
                        .phoneNo(request.getPhoneNo())
                        .age(request.getAge())
                        .gender(request.getGender())
                        .dob(request.getDob())
                        .streetName(request.getStreetName())
                        .city(request.getCity())
                        .zipCode(request.getZipCode())
                        .address(request.getAddress())
                        .identificationType(request.getIdentificationType())
                        .identificationID(request.getIdentificationID())
                        .createdAt(new Date())
                        .build();

            log.info("Customer Detail Is Being Saved");
            
            Customer savedCustomer=customerRepository.save(customer);

            log.info("Customer Detail Got Saved");

            AccountRequest accountRequest=AccountRequest.builder()
                                    .customerId(savedCustomer.getCustomerId())
                                    .ifscCode("SBIN00900")
                                    .accountType(request.getAccountType())
                                    .build();
            
            log.info("Account Number Is Being Generated");

            AccountResponse accountResponse=accountManagementService.generateAccount(accountRequest);

            log.info("Account Number Generated");

            CustomerAddResponse customerAddResponse=CustomerAddResponse.builder()
                                .firstName(savedCustomer.getFirstName())
                                .lastName(savedCustomer.getLastName())
                                .accountNumber(accountResponse.getAccountNumber())
                                .ifscCode(accountResponse.getIfscCode())
                                .build();

            log.info("Returning The Response");
            
            return customerAddResponse;
        }
        throw new CustomerAlreadyExistException("Customer Already Exist!");
    }

    @Override
    public List<CustomerDto> getAllCustomer() 
    {
        log.info("getAllCustomer Method Called");
        List<Customer>customerList=customerRepository.findAll();

        log.info("Returning the list of customer");
        return customerList.stream().map(customer->modelMapper.map(customer, CustomerDto.class))
        .collect(Collectors.toList());
    }

    @Override
    public CustomerDto getCustomer(int customerId) throws NoCustomerFoundException 
    {
        log.info("getCustomer Method got called");
        Customer customer=customerRepository.findById(customerId).
        orElseThrow(()->new NoCustomerFoundException("Customer Not found"));

        log.info("Mapping the customer with customerdto");
        CustomerDto customerDto=modelMapper.map(customer, CustomerDto.class);

        log.info("returning the response");
        return customerDto;
    }

    @Override
    public int retrieveCustomerID(String identificationNumber) throws NoCustomerFoundException 
    {
        log.info("retrievecustomerID method called");
        Customer customer=customerRepository.findByIdentificationID(identificationNumber);
        if(customer!=null)
        {
            log.info("returning the customer id");
            return customer.getCustomerId();
        }
        log.info("Exception got thrown");
        throw new NoCustomerFoundException("Invalid Customer Identification ID");
    }

    @Override
    @Transactional
    public DeleteCustomerResponse deleteCustomer(String identificationID, String email) throws NoCustomerFoundException 
    {
        log.info("delete customer method got called");
        Customer customer=customerRepository.findByEmailAndIdentificationID(email, identificationID);
        if(customer!=null)
        {
            log.info("Making the response object");
            DeleteCustomerResponse deleteCustomerResponse=DeleteCustomerResponse.builder()
                                    .email(customer.getEmail())
                                    .build(); 
                                    
            log.info("Calling the delete account method from account management service");
            accountManagementService.deleteAllAccountByCustomerId(customer.getCustomerId());

            log.info("mapping the customer to oldcustomerdto");
            OldCustomer oldCustomer=modelMapper.map(customer, OldCustomer.class);

            log.info("Old customer is saved to DB");
            oldCustomerRepository.save(oldCustomer);

            log.info("Customer is being deleted");
            customerRepository.delete(customer);

            log.info("returning the response");
            return deleteCustomerResponse;
        }
        throw new NoCustomerFoundException("No Customer Found");
    }

    @Override
    @Transactional
    public SuccessResponse updateCustomer(int customerId, CustomerManagementRequest customerManagementRequest) throws NoCustomerFoundException, CustomerDetailUpdateException 
    {
        log.info("update customer method called");
        Customer customer=customerRepository.findById(customerId)
                            .orElseThrow(()->new NoCustomerFoundException("Customer Doesn't Exist"));
        
        log.info("Setting the properties");
        customer.setFirstName(customerManagementRequest.getFirstName());
        customer.setLastName(customerManagementRequest.getLastName());
        customer.setAge(customerManagementRequest.getAge());
        customer.setCity(customerManagementRequest.getCity());
        customer.setAddress(customerManagementRequest.getAddress());
        customer.setDob(customerManagementRequest.getDob());
        customer.setEmail(customerManagementRequest.getEmail());
        customer.setGender(customerManagementRequest.getGender());
        customer.setIdentificationID(customerManagementRequest.getIdentificationID());
        customer.setIdentificationType(customerManagementRequest.getIdentificationType());
        customer.setZipCode(customerManagementRequest.getZipCode());
        customer.setStreetName(customerManagementRequest.getStreetName());
        customer.setPhoneNo(customerManagementRequest.getPhoneNo());

        

        log.info("Saving the updated the customer");
        customerRepository.save(customer);

        log.info("Generating the response object");
        SuccessResponse successResponse=SuccessResponse.builder()
                                        .success("Success")
                                        .build();

        log.info("returning the response");                                
        return successResponse;
    }

    @Override
    @Transactional
    public void deleteCustomerByCustomerId(int customerId) throws NoCustomerFoundException, MappingException 
    {
        log.info("deletecustomerbycustomerid method called");
        Customer customer=customerRepository.findById(customerId)
                 .orElseThrow(()-> new NoCustomerFoundException("Customer Doesn't Exist"));

        log.info("customer is mapped to oldcustomer");
        OldCustomer oldCustomer=modelMapper.map(customer, OldCustomer.class);
        if(oldCustomer!=null)
        {
            log.info("oldcustomer is being saved");
            oldCustomerRepository.save(oldCustomer);

            log.info("customer is being deleted");
            customerRepository.delete(customer);
            return;
        }
        throw new MappingException("Something went wrong while mapping");
    }
}













//Constructor based Injection.
    // public CustomerManagementImplementation
    // (
    //     CustomerRepository customerRepository, 
    //     ModelMapper modelMapper, 
    //     AccountManagementService accountManagementService,
    //     OldCustomerRepository oldCustomerRepository
    // )
    // {
    //     this.customerRepository=customerRepository;
    //     this.modelMapper=modelMapper;
    //     this.accountManagementService=accountManagementService;
    //     this.oldCustomerRepository=oldCustomerRepository;
    // }
