package org.example.library.controller;

import jakarta.validation.Valid;
import org.example.library.dto.BookCreateDTO;
import org.example.library.dto.BookUpdateStockDTO;
import org.example.library.entity.Book;
import org.example.library.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<String> createBook(
            @ModelAttribute BookCreateDTO dto) {

        bookService.createBook(dto);

        return ResponseEntity.ok("Tạo sách thành công");
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<String> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto) {

        bookService.updateBook(id, dto);

        return ResponseEntity.ok("Cập nhật số lượng tồn thành công");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(
            @PathVariable Long id) {

        return ResponseEntity.ok(bookService.getBookById(id));
    }
}