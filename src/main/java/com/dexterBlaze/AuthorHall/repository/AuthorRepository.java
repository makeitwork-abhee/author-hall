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
            VALUES (:author.name, :author.gender, :author.age, :author.email);
            """, nativeQuery = true)
    public void addAuthor(@Param("author") Author author);


}
