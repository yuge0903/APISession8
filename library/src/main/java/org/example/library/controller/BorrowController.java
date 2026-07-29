package org.example.library.controller;

import jakarta.validation.Valid;
import org.example.library.dto.BorrowCreateDTO;
import org.example.library.service.BorrowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @PostMapping
    public ResponseEntity<String> createBorrow(
            @Valid @RequestBody BorrowCreateDTO dto) {

        borrowService.createBorrow(dto);

        return ResponseEntity.ok("Tạo phiếu mượn thành công");
    }
}