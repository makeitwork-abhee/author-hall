package com.dexterBlaze.AuthorHall.service;

import com.dexterBlaze.AuthorHall.dto.BookDto;
import com.dexterBlaze.AuthorHall.entity.Book;
import com.dexterBlaze.AuthorHall.mapper.GenericMapper;
import com.dexterBlaze.AuthorHall.repository.BookRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    public final BookRepository bookRepository;
    public final GenericMapper mapper;

    @Transactional
    public void addBook(BookDto bookDto) {
        Book book = Book.builder().build();
        mapper.BookDtoToBook(bookDto, book);
        bookRepository.addBook(book.getTitle(),
                book.getIsbn13(),
                book.getGenre(),
                book.getPublicationDate(),
                book.getAuthor().getId());
    }

    public List<Book> allBookByAnAuthor(Long authorId) {
        return bookRepository.allBooksByAnAuthor(authorId);
    }

    public Iterable<Book> getBooksByPagination(Integer page, Integer size, Sort sort) {

        Iterable<Book>  pageable = bookRepository.findAll(PageRequest.of(page, size, sort));

        return pageable;
    }
}
