package com.dexterBlaze.AuthorHall.repository;

import com.dexterBlaze.AuthorHall.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    @Modifying
    @Query(value = """
            INSERT INTO author (name, gender, age, email)
            VALUES (:name, :gender, :age, :email);
            """, nativeQuery = true)
    void addAuthor(@Param("name") String name,
                   @Param("gender") String gender,
                   @Param("age") Integer age,
                   @Param("email") String email);

    @Modifying
    @Query(value = """
            DELETE FROM author 
            WHERE id = :authorId
            """, nativeQuery = true)
    void deleteAuthor(@Param("authorId") Long authorId);
}
