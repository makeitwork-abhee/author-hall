package com.dexterBlaze.AuthorHall.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthorDto {
    @NotNull
    private String name;

    private String gender;

    @Min(value = 1, message = "Age must be a non-negative integer")
    @Max(value = 150)
    private Integer age;

    @NotNull
    @Email(message = "Invalid email format")
    private String email;
}
