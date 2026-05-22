package com.customermanagementservice.model;

public enum IdentificationType 
{
    AADHAR, PAN, DRIVING_LICENCE, VOTER_ID;
    
    public static IdentificationType fromString(String value) 
    {
        if (value != null) 
        {
            for (IdentificationType identificationType : IdentificationType.values()) 
            {
                if (identificationType.name().equalsIgnoreCase(value)) 
                {
                    return identificationType;
                }
            }
        }
        throw new IllegalArgumentException("Invalid gender: " + value);
    }
}
