package com.customermanagementservice.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Customer 
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int customerId;

    private String firstName;
    private String lastName;

    @Column(name="email",unique = true)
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

    @Column(name="identification_id", unique = true)
    private String identificationID;

    private Date createdAt;
}
