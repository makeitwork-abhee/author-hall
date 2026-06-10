package com.dexterBlaze.AuthorHall.controller;

import com.dexterBlaze.AuthorHall.dto.BookDto;
import com.dexterBlaze.AuthorHall.entity.Book;
import com.dexterBlaze.AuthorHall.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookController {

    public final BookService bookService;

    @PostMapping("/add")
    public void addBook(@Valid @RequestBody BookDto bookDto) {
        bookService.addBook(bookDto);
    }

    @GetMapping("/id/{authorId}")
    public List<Book> getBooksByAuthorId(@PathVariable Long authorId) {
        return bookService.allBookByAnAuthor(authorId);
    }

    @GetMapping
    public Iterable<Book> getTicketsByPagination(
            @RequestParam(name = "page", defaultValue = "0",required = false) Integer page,
            @RequestParam(name = "size", defaultValue = "1",required = false) Integer size,
            @RequestParam(name = "sortBy", defaultValue = "id") String sortBy,
            @RequestParam(name = "direction", defaultValue = "asc", required = false) String direction) {
        Sort sort = direction.equalsIgnoreCase("asc") ?
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

        return bookService.getBooksByPagination(page, size, sort);
    }
}
