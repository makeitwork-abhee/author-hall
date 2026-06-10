package com.dexterBlaze.AuthorHall.dto;

import com.dexterBlaze.AuthorHall.entity.Author;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookDto {
    @NotNull
    private String title;

    @NotNull(message = "ISBN13 cannot be null")
    @Min(value = 1000000000000L, message = "ISBN13 must be a 13-digit number")
    @Max(value = 9999999999999L, message = "ISBN13 must be a 13-digit number")
    private Long isbn13;

    @NotNull
    private String genre;

    @PastOrPresent(message = "Publication date cannot be in the future")
    private LocalDate publicationDate;

    @NotNull
    private Author author;
}
