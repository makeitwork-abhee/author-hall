package com.dexterBlaze.AuthorHall.mapper;

import com.dexterBlaze.AuthorHall.dto.AuthorDto;
import com.dexterBlaze.AuthorHall.dto.BookDto;
import com.dexterBlaze.AuthorHall.entity.Author;
import com.dexterBlaze.AuthorHall.entity.Book;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface GenericMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void AuthorDtoToAuthor(AuthorDto ticketDto, @MappingTarget Author ticket);

                            //source             //map to
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void BookDtoToBook(BookDto bookDto, @MappingTarget Book book);
}
