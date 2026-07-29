package org.example.library.service.impl;

import org.example.library.dto.BorrowCreateDTO;
import org.example.library.entity.Borrow;
import org.example.library.repository.BorrowRepository;
import org.example.library.service.BorrowService;
import org.springframework.stereotype.Service;

@Service
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRepository borrowRepository;

    public BorrowServiceImpl(BorrowRepository borrowRepository) {
        this.borrowRepository = borrowRepository;
    }

    @Override
    public void createBorrow(BorrowCreateDTO dto) {

        Borrow borrow = new Borrow();

        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());

        borrowRepository.save(borrow);
    }
}