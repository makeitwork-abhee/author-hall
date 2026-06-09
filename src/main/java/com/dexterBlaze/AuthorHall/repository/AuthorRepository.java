package com.dexterBlaze.AuthorHall.repository;

import com.dexterBlaze.AuthorHall.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

}
