package com.customermanagementservice.model;

public enum Gender 
{
    MALE, FEMALE, OTHER;
    public static Gender fromString(String value) 
    {
        if (value != null) 
        {
            for (Gender gender : Gender.values()) 
            {
                if (gender.name().equalsIgnoreCase(value)) 
                {
                    return gender;
                }
            }
        }
        throw new IllegalArgumentException("Invalid gender: " + value);
    }
}
