package com.dexterBlaze.AuthorHall.repository;

import com.dexterBlaze.AuthorHall.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    @Modifying
    @Query(value = """
            INSERT INTO book (title, isbn13, genre, publication_date, author_id)
            VALUES (:title, :isbn13, :genre, :publicationDate, :authorId);
            """, nativeQuery = true)
    void addBook(@Param("title") String title,
                 @Param("isbn13") Long isbn13,
                 @Param("genre") String genre,
                 @Param("publicationDate") LocalDate publicationDate,
                 @Param("authorId") Long authorId
                 );

    @Query(value = """
            SELECT * FROM book
            WHERE author_id = :authorId;
            """, nativeQuery = true)
    List<Book> allBooksByAnAuthor(@Param("authorId") Long authorId);
}
