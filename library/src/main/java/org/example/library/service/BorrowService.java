package org.example.library.service;

import org.example.library.dto.BorrowCreateDTO;

public interface BorrowService {

    void createBorrow(BorrowCreateDTO dto);

}