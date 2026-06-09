package com.dexterBlaze.AuthorHall.service;

import com.dexterBlaze.AuthorHall.dto.AuthorDto;
import com.dexterBlaze.AuthorHall.entity.Author;
import com.dexterBlaze.AuthorHall.mapper.GenericMapper;
import com.dexterBlaze.AuthorHall.repository.AuthorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthorService {

    public final AuthorRepository authorRepository;
    public final GenericMapper mapper;

    public void addAuthor(AuthorDto authorDto) {
        Author author = Author.builder().build();
        mapper.AuthorDtoToAuthor(authorDto, author);
        authorRepository.addAuthor(author.getName(), author.getGender(), author.getAge(), author.getEmail());
    }

    public Author getAuthorById(Long authorId) {
        return  authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found for id: " + authorId));
    }
}
