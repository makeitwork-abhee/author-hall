package com.dexterBlaze.AuthorHall.controller;

import com.dexterBlaze.AuthorHall.dto.AuthorDto;
import com.dexterBlaze.AuthorHall.entity.Author;
import com.dexterBlaze.AuthorHall.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/author")
//@RequiredArgsConstructor
public class AuthorController {
    public final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
        System.out.println("author controller created");
    }


    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public void addAuthor(@RequestBody AuthorDto authorDto) {
        authorService.addAuthor(authorDto);
    }

    @GetMapping("/id/{authorId}")
    @ResponseStatus(HttpStatus.FOUND)
    public Author getAuthorById(@PathVariable Long authorId){
        return authorService.getAuthorById(authorId);
    }
}
