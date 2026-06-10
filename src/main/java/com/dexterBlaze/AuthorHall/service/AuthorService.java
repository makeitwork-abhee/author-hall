package com.dexterBlaze.AuthorHall.service;

import com.dexterBlaze.AuthorHall.dto.AuthorDto;
import com.dexterBlaze.AuthorHall.entity.Author;
import com.dexterBlaze.AuthorHall.exception.AuthorNotFoundException;
import com.dexterBlaze.AuthorHall.mapper.GenericMapper;
import com.dexterBlaze.AuthorHall.repository.AuthorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthorService {

    public final AuthorRepository authorRepository;
    public final GenericMapper mapper;

    @Transactional
    public void addAuthor(AuthorDto authorDto) {
        Author author = Author.builder().build();
        mapper.AuthorDtoToAuthor(authorDto, author);
        authorRepository.addAuthor(author.getName(), author.getGender(), author.getAge(), author.getEmail());
    }

    public Author getAuthorById(Long authorId) {
        return  authorRepository.findById(authorId)
                .orElseThrow(() -> new AuthorNotFoundException("Author not found for id: " + authorId));
    }

    @Transactional
    public void deleteAuthorById(Long authorId) {
        authorRepository.deleteAuthor(authorId);
    }

    @Transactional
    public void updateAuthorById(Long authorId, AuthorDto authorDto) {
        Author author = getAuthorById(authorId);
        mapper.AuthorDtoToAuthor(authorDto, author);
        authorRepository.save(author);
    }
}
