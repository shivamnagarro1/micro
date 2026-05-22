package com.customermanagementservice.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class OldCustomer 
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int oldCustomerId;

    private int customerId;

    private String firstName;
    private String lastName;

    private String email;
    private String phoneNo;
    private int age;
    private String gender;
    private String dob;
    private String streetName;
    private String city;
    private String address;
    private String zipCode;
    private String identificationType;

    private String identificationID;

    private Date createdAt;

}
