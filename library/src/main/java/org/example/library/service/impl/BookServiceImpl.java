package org.example.library.service.impl;

import org.example.library.dto.BookCreateDTO;
import org.example.library.dto.BookUpdateStockDTO;
import org.example.library.entity.Book;
import org.example.library.exception.ResourceNotFoundException;
import org.example.library.repository.BookRepository;
import org.example.library.service.BookService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    private static final String UPLOAD_DIR = "uploads";

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void createBook(BookCreateDTO dto) {

        MultipartFile file = dto.getCoverImage();
        String fileName = file.getOriginalFilename();

        try {

            Path uploadPath = Paths.get(System.getProperty("user.dir"), UPLOAD_DIR);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Path filePath = uploadPath.resolve(fileName);

            file.transferTo(filePath);

            Book book = new Book();
            book.setTitle(dto.getTitle());
            book.setAuthor(dto.getAuthor());
            book.setStock(dto.getStock());
            book.setCoverUrl(fileName);

            bookRepository.save(book);

        } catch (IOException e) {
            throw new RuntimeException("Upload file thất bại", e);
        }
    }

    @Override
    public void updateBook(Long id, BookUpdateStockDTO dto) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy sách có id = " + id));

        book.setStock(dto.getStock());

        bookRepository.save(book);
    }

    @Override
    public Book getBookById(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy sách có id = " + id));
    }
}