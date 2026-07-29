package org.example.library.service;

import org.example.library.dto.BookCreateDTO;
import org.example.library.dto.BookUpdateStockDTO;
import org.example.library.entity.Book;

public interface BookService {

    void createBook(BookCreateDTO dto);

    void updateBook(Long id, BookUpdateStockDTO dto);

    Book getBookById(Long id);
}