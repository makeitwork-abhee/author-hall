package com.dexterBlaze.AuthorHall.repository;

import com.dexterBlaze.AuthorHall.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
}
