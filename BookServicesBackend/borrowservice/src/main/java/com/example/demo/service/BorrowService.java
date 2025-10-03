package com.example.demo.service;

import com.example.demo.entity.Borrow;
import com.example.demo.repo.BorrowRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BorrowService {

	@Autowired
	private BorrowRepository borrowRepository;

	public Borrow addBorrow(Borrow borrow) {
		return borrowRepository.save(borrow);
	}

	public List<Borrow> getAllBorrows() {
		return borrowRepository.findAll();
	}

	public Borrow getBorrowById(Long id) {
		return borrowRepository.findById(id).orElse(null);
	}
	
	public void deleteBorrow(Long id) {
        borrowRepository.deleteById(id);
    }
	
	public Borrow updateBorrow(Long id, Borrow updatedBorrow) {
        Optional<Borrow> optionalBorrow = borrowRepository.findById(id);
        if(optionalBorrow.isPresent()) {
            Borrow existing = optionalBorrow.get();
            existing.setBookId(updatedBorrow.getBookId());
            existing.setUserId(updatedBorrow.getUserId());
            existing.setBorrowDate(updatedBorrow.getBorrowDate());
            existing.setReturnDate(updatedBorrow.getReturnDate());
            return borrowRepository.save(existing);
        }
        return null;
    }
}
