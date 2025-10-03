package com.example.demo.controller;

import com.example.demo.entity.Borrow;
import com.example.demo.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/borrows")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    // ✅ Create a new borrow record
    @PostMapping
    public Borrow addBorrow(@RequestBody Borrow borrow) {
        return borrowService.addBorrow(borrow);
    }

    // ✅ Get all borrow records
    @GetMapping
    public List<Borrow> getAllBorrows() {
        return borrowService.getAllBorrows();
    }

    // ✅ Get a borrow record by ID
    @GetMapping("/{id}")
    public Borrow getBorrow(@PathVariable Long id) {
        return borrowService.getBorrowById(id);
    }

    // ✅ Update a borrow record by ID
    @PutMapping("/{id}")
    public Borrow updateBorrow(@PathVariable Long id, @RequestBody Borrow borrow) {
        return borrowService.updateBorrow(id, borrow);
    }

    // ✅ Delete a borrow record by ID
    @DeleteMapping("/{id}")
    public void deleteBorrow(@PathVariable Long id) {
        borrowService.deleteBorrow(id);
    }
}
