package com.customermanagementservice.dto;

import com.customermanagementservice.utils.ValidAccountType;
import com.customermanagementservice.utils.ValidGender;
import com.customermanagementservice.utils.ValidIdentificationType;
import com.customermanagementservice.utils.Validlength;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerManagementRequest 
{
    @Validlength(min=3)
    private String firstName;

    @Validlength(min=4)
    private String lastName;

    @Email(message="Invalid E-mail")
    private String email;

    @Pattern(regexp = "^\\d{10}$", message = "invalid mobile number")
    private String phoneNo;

    @Min(18)
    private int age;

    @ValidGender
    private String gender;

    @NotBlank
    private String dob;

    @Validlength(min=4)
    private String streetName;

    @Validlength(min=5)
    private String city;

    @Validlength(min=10)
    private String address;

    @Validlength(min=6)
    private String zipCode;

    @ValidIdentificationType
    private String identificationType;

    @Validlength(min=6)
    private String identificationID;

    @ValidAccountType
    private String accountType;
}
